package com.devdooly.notificationedge.data.repository

import android.app.Application
import android.app.PendingIntent
import android.app.RemoteInput
import android.content.ComponentName
import android.content.Intent
import android.provider.Settings
import androidx.test.core.app.ApplicationProvider
import com.devdooly.notificationedge.data.model.EdgeNotification
import com.devdooly.notificationedge.data.model.MessageItem
import com.devdooly.notificationedge.data.model.NotificationActionItem
import com.devdooly.notificationedge.service.NotificationListener
import com.devdooly.notificationedge.util.PrivacyConsent
import io.mockk.every
import io.mockk.mockk
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config
import java.io.File

/** 실제 빠른 답장 전송 뒤 원앱의 MessagingStyle 알림이 돌아오는 흐름을 검증한다. */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [26, 34])
class NotificationQuickReplyTest {
    private lateinit var application: Application
    private lateinit var consent: PrivacyConsent
    private lateinit var original: EdgeNotification
    private lateinit var action: NotificationActionItem

    @Before
    fun setUp() {
        application = ApplicationProvider.getApplicationContext()
        consent = PrivacyConsent.getInstance(application)
        consent.revokeDisclosure()
        NotificationRepository.clearMemoryOnly()
        setNotificationAccess(true)
        assertTrue(consent.acceptDisclosure())
        original = notification("first", "테스트 대화")
        NotificationRepository.addOrUpdateNotification(original)
        val pendingIntent = PendingIntent.getBroadcast(
            application, 702, Intent("example.QUICK_REPLY").setPackage(application.packageName),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_MUTABLE
        )
        action = NotificationActionItem("답장", pendingIntent, true, "reply")
    }

    @After
    fun tearDown() {
        consent.revokeDisclosure()
        setNotificationAccess(false)
        NotificationRepository.clearMemoryOnly()
        val consentFile = File(application.noBackupFilesDir, PrivacyConsent.CONSENT_FILE)
        listOf(consentFile, File("${consentFile.path}.bak"), File("${consentFile.path}.new")).forEach { it.delete() }
    }

    @Test
    fun `한 번 보낸 답장의 늦은 반사 알림은 로컬 행을 대체한다`() {
        val beforeBroadcasts = shadowOf(application).broadcastIntents.size
        send("확인했습니다")
        val local = outgoing().single()
        assertNotNull(local.localReplyId)
        assertEquals(beforeBroadcasts + 1, shadowOf(application).broadcastIntents.size)
        assertEquals("확인했습니다", RemoteInput.getResultsFromIntent(
            shadowOf(application).broadcastIntents.last()
        ).getCharSequence("reply"))

        val echo = own("확인했습니다", local.timestamp + 30_000L)
        postEcho(echo)

        assertEquals(listOf(echo), outgoing())
        assertEquals(2, messages().size)
    }

    @Test
    fun `같은 반사 알림이 재게시되어도 답장이 늘어나지 않는다`() {
        send("확인")
        val echo = own("확인", outgoing().single().timestamp + 10L)
        repeat(3) { postEcho(echo) }

        assertEquals(listOf(echo), outgoing())
        assertEquals(2, messages().size)
    }

    @Test
    fun `같은 문장을 두 번 보내면 각각의 반사 알림과 일대일로 합친다`() {
        send("네")
        val firstLocal = outgoing().single()
        send("네")
        assertEquals(2, outgoing().size)
        assertTrue(outgoing().all { it.localReplyId != null })
        assertEquals(2, outgoing().map { it.localReplyId }.distinct().size)
        val firstEcho = own("네", firstLocal.timestamp + 20L)
        postEcho(firstEcho)
        assertEquals(2, outgoing().size)
        assertEquals(1, outgoing().count { it.localReplyId != null })

        val secondEcho = own("네", firstLocal.timestamp + 40L)
        postEcho(firstEcho, secondEcho)
        repeat(2) { postEcho(firstEcho, secondEcho) }

        assertEquals(listOf(firstEcho, secondEcho), outgoing())
        assertEquals(3, messages().size)
    }

    @Test
    fun `이미 받은 과거 반사 알림이 다음 동일 문장 답장을 소비하지 않는다`() {
        send("알겠습니다")
        val oldEcho = own("알겠습니다", outgoing().single().timestamp + 5L)
        postEcho(oldEcho)
        send("알겠습니다")
        postEcho(oldEcho)

        assertEquals(2, outgoing().size)
        assertEquals(1, outgoing().count { it.localReplyId != null })
        val nextEcho = own("알겠습니다", oldEcho.timestamp + 5L)
        postEcho(oldEcho, nextEcho)
        assertEquals(listOf(oldEcho, nextEcho), outgoing())
    }

    @Test
    fun `동일 시각의 로컬 답장도 전송 식별자가 다르면 모두 보존한다`() {
        // 실제 전송의 ID 발급은 위 테스트에서 검증한다. 여기서는 시계 속도에 의존하지 않고
        // 같은 시각·본문 충돌을 구성해 병합 과정이 두 전송을 보존하는지 검증한다.
        val timestamp = System.currentTimeMillis()
        val locals = listOf(
            MessageItem("나", "같은 답장", timestamp, isFromUser = true, localReplyId = 101L),
            MessageItem("나", "같은 답장", timestamp, isFromUser = true, localReplyId = 102L)
        )
        NotificationRepository.addOrUpdateNotification(original.copy(messages = original.messages + locals))
        NotificationRepository.addOrUpdateNotification(original)

        assertEquals(locals, outgoing())
        postEcho(own("같은 답장", timestamp + 1L), own("같은 답장", timestamp + 2L))
        assertEquals(2, outgoing().size)
        assertTrue(outgoing().all { it.localReplyId == null })
    }

    @Test
    fun `같은 본문과 시각인 반사 알림 두 개는 각각의 임시 답장을 대체한다`() {
        send("동일한 답장")
        send("동일한 답장")
        val echo = own("동일한 답장", outgoing().first().timestamp + 10L)

        repeat(3) { postEcho(echo, echo) }

        assertEquals(listOf(echo, echo), outgoing())
        assertEquals(3, messages().size)
        assertTrue(outgoing().all { it.localReplyId == null })
    }

    @Test
    fun `다른 대화방과 다른 앱의 같은 본문 반사 알림은 로컬 답장과 합치지 않는다`() {
        send("답장")
        val local = outgoing().single()
        val otherRoom = notification("second", "다른 대화").copy(messages = listOf(own("답장", local.timestamp + 5L)))
        val otherApp = notification("third", original.title).copy(
            packageName = "example.other", messages = listOf(own("답장", local.timestamp + 5L))
        )
        NotificationRepository.addOrUpdateNotification(otherRoom)
        NotificationRepository.addOrUpdateNotification(otherApp)

        assertEquals(3, NotificationRepository.notifications.value.size)
        assertEquals(local, outgoing().single())
        assertNotNull(outgoing().single().localReplyId)
    }

    @Test
    fun `수신자의 같은 본문과 오래된 본인 메시지는 새 로컬 답장을 소비하지 않는다`() {
        send("같은 본문")
        val local = outgoing().single()
        val incoming = MessageItem("상대방", "같은 본문", local.timestamp + 5L)
        val oldOwn = own("같은 본문", local.timestamp - 60_000L)
        postEcho(oldOwn, incoming)

        assertEquals(2, outgoing().size)
        assertTrue(messages().contains(incoming))
        assertTrue(outgoing().contains(local))
    }

    @Test
    fun `전송 도중 동기적으로 돌아온 반사 알림도 한 행만 남긴다`() {
        val pendingIntent = mockk<PendingIntent>()
        val echo = own("빠른 응답", System.currentTimeMillis() + 10L)
        every { pendingIntent.send(application, 0, any<Intent>()) } answers {
            postEcho(echo)
        }

        NotificationRepository.sendQuickReply(
            application, original.key, NotificationActionItem("답장", pendingIntent, true, "reply"), "빠른 응답"
        )

        assertEquals(listOf(echo), outgoing())
        assertEquals(2, messages().size)
    }

    @Test
    fun `취소된 전송은 임시 답장만 제거하고 원래 메시지와 미리보기를 보존한다`() {
        val before = NotificationRepository.notifications.value.single()
        action.actionIntent!!.cancel()
        send("실패할 답장")

        assertEquals(before, NotificationRepository.notifications.value.single())
        assertTrue(outgoing().isEmpty())
    }

    @Test
    fun `이력이 50개인 상태에서 취소된 전송도 가장 오래된 메시지를 잃지 않는다`() {
        val fullHistory = original.copy(messages = (0 until 50).map { index ->
            MessageItem("상대방", "수신 이력 $index", original.timestamp + index)
        })
        NotificationRepository.clearMemoryOnly()
        NotificationRepository.addOrUpdateNotification(fullHistory)
        val before = NotificationRepository.notifications.value.single()
        action.actionIntent!!.cancel()

        send("실패할 51번째 메시지")

        assertEquals(before, NotificationRepository.notifications.value.single())
        assertEquals(50, messages().size)
        assertEquals("수신 이력 0", messages().first().text)
    }

    @Test
    fun `반사 알림 시각의 허용 경계인 5초 전과 120초 후는 로컬 행과 합친다`() {
        listOf(-5_000L, 120_000L).forEach { offset ->
            NotificationRepository.clearMemoryOnly()
            NotificationRepository.addOrUpdateNotification(original)
            send("경계 답장")
            val echo = own("경계 답장", outgoing().single().timestamp + offset)

            postEcho(echo)

            assertEquals("시각 차이=$offset", listOf(echo), outgoing())
        }
    }

    @Test
    fun `허용 시각 범위 밖인 과거와 늦은 본인 메시지는 독립된 행으로 보존한다`() {
        listOf(-5_001L, 120_001L).forEach { offset ->
            NotificationRepository.clearMemoryOnly()
            NotificationRepository.addOrUpdateNotification(original)
            send("범위 밖 답장")
            val local = outgoing().single()
            val echo = own("범위 밖 답장", local.timestamp + offset)

            postEcho(echo)
            postEcho(echo)

            assertEquals("시각 차이=$offset", 2, outgoing().size)
            assertTrue(outgoing().contains(local))
            assertTrue(outgoing().contains(echo))
        }
    }

    @Test
    fun `같은 대화의 알림 키가 바뀌어도 새 반사 알림이 임시 답장을 대체한다`() {
        send("키 변경 답장")
        val echo = own("키 변경 답장", outgoing().single().timestamp + 10L)

        NotificationRepository.addOrUpdateNotification(original.copy(
            key = "replacement-key", messages = original.messages + echo,
            text = echo.text, timestamp = echo.timestamp
        ))

        val merged = NotificationRepository.notifications.value.single()
        assertEquals("replacement-key", merged.key)
        assertEquals(listOf(echo), merged.messages.filter { it.isFromUser })
        assertEquals(2, merged.messages.size)
    }

    @Test
    fun `동의 전과 일시 중지 후와 철회 후에는 전송과 임시 행 생성이 금지된다`() {
        consent.revokeDisclosure()
        NotificationRepository.addOrUpdateNotification(original)
        val beforeBroadcasts = shadowOf(application).broadcastIntents.size
        send("동의 전")
        assertTrue(outgoing().isEmpty())
        assertTrue(consent.acceptDisclosure())
        NotificationRepository.addOrUpdateNotification(original)
        consent.pauseProcessing()
        NotificationRepository.addOrUpdateNotification(original)
        send("중지 후")
        assertTrue(outgoing().isEmpty())
        assertTrue(consent.resumeProcessing())
        consent.revokeDisclosure()
        NotificationRepository.addOrUpdateNotification(original)
        send("철회 후")

        assertTrue(outgoing().isEmpty())
        assertEquals(beforeBroadcasts, shadowOf(application).broadcastIntents.size)
        assertFalse(consent.canProcessNotifications())
    }

    @Test
    fun `원앱에서 직접 보낸 동일 문장은 로컬 전송이 없으면 모두 보존한다`() {
        val first = own("네", System.currentTimeMillis())
        val second = own("네", first.timestamp + 1L)
        postEcho(first, second)

        assertEquals(listOf(first, second), outgoing())
        assertTrue(outgoing().all { it.localReplyId == null })
    }

    @Test
    fun `로컬 전송 없이 수신한 동일 시각과 본문의 본인 메시지 두 개도 재게시에서 유지한다`() {
        val sourceMessage = own("원앱의 동일 답장", System.currentTimeMillis())

        repeat(3) { postEcho(sourceMessage, sourceMessage) }

        assertEquals(listOf(sourceMessage, sourceMessage), outgoing())
        assertEquals(3, messages().size)
        assertTrue(outgoing().all { it.localReplyId == null })
    }

    @Test
    fun `메모리를 비운 뒤 다시 수신한 반사 알림에는 임시 답장이 부활하지 않는다`() {
        send("비우기 전")
        val echo = own("비우기 전", outgoing().single().timestamp + 10L)
        NotificationRepository.clearMemoryOnly()
        postEcho(echo)

        assertEquals(listOf(echo), outgoing())
        assertNull(outgoing().single().localReplyId)
    }

    private fun send(text: String) = NotificationRepository.sendQuickReply(application, original.key, action, text)

    private fun postEcho(vararg messages: MessageItem) = NotificationRepository.addOrUpdateNotification(
        original.copy(
            messages = original.messages + messages,
            text = messages.lastOrNull()?.text ?: original.text,
            timestamp = messages.lastOrNull()?.timestamp ?: original.timestamp
        )
    )

    private fun messages() = NotificationRepository.notifications.value.single { it.key == original.key }.messages
    private fun outgoing() = messages().filter { it.isFromUser }
    private fun own(text: String, timestamp: Long) = MessageItem("나", text, timestamp, isFromUser = true)

    private fun notification(key: String, title: String) = EdgeNotification(
        key = key, id = key.hashCode(), packageName = "example.chat", appName = "테스트 앱",
        title = title, text = "수신된 테스트 메시지", timestamp = System.currentTimeMillis() - 60_000L,
        messages = listOf(MessageItem("상대방", "수신된 테스트 메시지", System.currentTimeMillis() - 60_000L))
    )

    private fun setNotificationAccess(enabled: Boolean) {
        Settings.Secure.putString(
            application.contentResolver, "enabled_notification_listeners",
            if (enabled) ComponentName(application, NotificationListener::class.java).flattenToString() else ""
        )
    }
}
