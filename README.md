<p align="right"><strong>한국어</strong> · <a href="README.en.md">English</a></p>

<p align="center">
  <img src="docs/readme/hero-ko.svg" alt="Slivue · 화면은 그대로. 알림은 바로. 화면 가장자리의 알림과 양방향 화살표를 표현한 브랜드 그래픽" width="1200" />
</p>

<p align="center">
  <strong>보던 화면 위에서 알림을 읽고, 답장을 보내세요.</strong><br />
  Slivue(슬리뷰)는 안드로이드의 최근 알림을 화면 가장자리 패널에 모아주는 앱입니다.
</p>

<p align="center">
  <a href="https://github.com/DevDooly/Slivue/releases/latest"><strong>최신 APK 받기 ↗</strong></a>
  &nbsp; · &nbsp;
  <a href="docs/PLAY_CLOSED_TEST_GUIDE.md">Play 테스트</a>
  &nbsp; · &nbsp;
  <a href="https://github.com/DevDooly/Slivue/issues">의견 남기기</a>
</p>

<p align="center"><sub>Android 8.0 이상 &nbsp; / &nbsp; 한국어·영어 &nbsp; / &nbsp; 무료·오픈소스</sub></p>

---

## 지금 하던 일을 이어가세요

<table>
  <tr>
    <td width="50%"><h3>모아서 확인</h3><p>화면 가장자리의 핸들을 밀면 최근 알림과 대화가 한곳에 열립니다. 뒤로가기로 키보드와 패널을 차례로 닫을 수 있습니다.</p></td>
    <td width="50%"><h3>그 자리에서 답장</h3><p>답장을 지원하는 알림이라면 패널에서 바로 전송하세요. 보낸 답장도 같은 대화 카드에 이어서 표시합니다.</p></td>
  </tr>
  <tr>
    <td><h3>필요한 알림만</h3><p>앱별 제외와 차단 키워드로 패널을 정리하세요. 필터는 Slivue의 표시를 조절하며 원래 앱의 메시지를 차단하지 않습니다.</p></td>
    <td><h3>내 손에 맞게</h3><p>핸들의 좌우 위치·크기, 패널 너비, 글꼴과 엣지 라이팅을 조절하세요. Galaxy에서는 Good Lock 제스처로도 열 수 있습니다.</p></td>
  </tr>
</table>

<details>
<summary><strong>실제 앱 화면 보기 — 알림 패널과 설정</strong></summary>

<br />
<p align="center">
  <img src="docs/readme/screenshots/ko-KR/panel-1.3.32.png" alt="한국어 합성 대화와 답장 버튼이 있는 Slivue 1.3.32 알림 패널" width="260" />
  &nbsp;
  <img src="docs/readme/screenshots/ko-KR/settings-1.3.32.png" alt="알림 필터·핸들·라이팅·글꼴 항목이 있는 Slivue 1.3.32 한국어 설정" width="260" />
</p>

**v1.3.32(162)** 실행 화면을 Android 16 에뮬레이터에서 직접 촬영했습니다. 로컬 Play 빌드와 합성 알림을 사용했습니다. [촬영 환경·원본 기록](docs/readme/screenshots/촬영기록.md)

</details>

## 시작하기

**지금 설치하려면** [GitHub 릴리스](https://github.com/DevDooly/Slivue/releases/latest)에서 `Slivue-vX.Y.Z.apk`를 받으세요. 기존 직접 배포판 사용자는 같은 배포판으로 업데이트합니다.

1. Slivue를 열고 알림 접근 고지를 읽습니다.
2. 사용할 기능에 필요한 **알림 접근·다른 앱 위에 표시·알림 보내기**를 안내에 따라 허용합니다. 권한 화면에서 뒤로가면 Slivue로 돌아옵니다.
3. **화면 가장자리 엣지 핸들**을 켜고, 핸들을 밀어 패널을 열어보세요.

빠른 답장은 원래 앱의 알림이 Android 답장 동작을 제공할 때 사용할 수 있습니다. 기기의 절전 정책과 전체 화면 앱에 따라 표시·백그라운드 동작에 차이가 있을 수 있습니다.

<details>
<summary>APK 무결성·설치 권한 안내</summary>

릴리스에 함께 있는 `.sha256` 값과 내려받은 APK의 SHA-256을 비교할 수 있습니다.

```powershell
Get-FileHash .\Slivue-vX.Y.Z.apk -Algorithm SHA256
```

직접 배포판의 인앱 업데이트는 사용자가 선택했을 때 Android 설치 화면을 엽니다. 이때 필요한 **알 수 없는 앱 설치** 권한은 알림 기능의 공통 필수 권한과 별개입니다. 설치가 차단되면 기기의 보안 안내와 파일 출처를 먼저 확인하세요.

</details>

### GitHub와 Google Play, 무엇이 다른가요?

| | GitHub 직접 배포판 | Google Play판 |
| --- | --- | --- |
| 설치·참여 | [최신 APK](https://github.com/DevDooly/Slivue/releases/latest) | [비공개 테스트 안내](docs/PLAY_CLOSED_TEST_GUIDE.md) — 등록·참여가 필요합니다. |
| 업데이트 | 앱에서 GitHub 릴리스 확인·APK 설치 | Play 스토어 |
| 글꼴·백업 | 로컬 폰트·선택 Google Fonts, 설정 백업 가능 | 로컬 폰트, 클라우드·기기 간 백업 제외 규칙 |
| 앱 식별자 | `com.devdooly.notificationedge` | `com.devdooly.slivue` |

두 배포판은 **별도 앱**으로 설치됩니다. 설정·데이터·권한은 자동 이전되지 않습니다. Play 테스트 참여와 정식 공개 출시는 구분하며, 날짜별 진행 상황은 [배포 점검표](docs/GOOGLE_PLAY_SUBMISSION_CHECKLIST.md)를 확인하세요.

### Galaxy 제스처로 열기

One Hand Operation+에서 **홈 화면 바로가기 → Slivue: 알림 패널 열기**를 선택하세요. 목록에 없으면 Slivue를 한 번 실행한 뒤 다시 확인합니다. 일반 ‘앱 실행’과는 다른 경로입니다.

영상의 자동 PiP 전환이 불편하다면 **패널 열기 전 영상 일시 정지** 옵션을 함께 확인하세요. 모든 영상 앱·실행 경로의 PiP를 차단하는 기능은 아닙니다. [Good Lock 설정 안내](docs/Samsung_Edge_Integration_Guide.md)

## 알림은 어떻게 처리하나요?

- **표시·분류·필터링은 기기에서 처리합니다.** 빠른 답장은 사용자가 전송할 때 원래 메시지 앱의 알림 동작으로 전달됩니다.
- **알림 이력은 메모리에 보관합니다.** 설정과 불러온 폰트는 내부 저장소에 별도로 남습니다. 중지·철회·메모리 이력 비우기는 원래 앱의 메시지를 삭제하지 않습니다.
- **처리는 직접 멈출 수 있습니다.** 설정에서 전체 서비스 중지·동의 철회를 선택하거나 Android에서 알림 접근을 해제할 수 있습니다.

Play판에는 인터넷 권한·자체 APK 업데이트·온라인 글꼴·진단 원문 내보내기가 없습니다. 직접 배포판은 업데이트 통신과 선택 글꼴 다운로드를 사용하므로 두 판의 처리 범위를 구분합니다. 광고·추적 SDK와 인앱 결제는 포함하지 않습니다.

[Play 개인정보처리방침](https://devdooly.github.io/Slivue/privacy/ko.html) · [영어 정책](https://devdooly.github.io/Slivue/privacy/en.html) · 문의 **vmdooly@gmail.com**

## 함께 만들기

문제나 아이디어는 [GitHub Issues](https://github.com/DevDooly/Slivue/issues)에 남겨주세요. 기기 모델·Android 버전·재현 순서가 도움이 됩니다. 개인 대화·인증번호·계정 정보는 가려주세요.

<details>
<summary><strong>개발 환경과 문서</strong></summary>

Kotlin · Jetpack Compose · DataStore / JDK 17 · Android SDK 36

```bash
git clone https://github.com/DevDooly/Slivue.git
cd Slivue
./gradlew assembleDirectDebug
```

Windows에서는 `gradlew.bat`을 사용합니다. `local.properties`에 Android SDK 경로가 필요하며, 릴리스 서명 정보는 저장소 밖에서 관리합니다.

- [구조·개발 참조](docs/DEVELOPMENT_REFERENCE.md)
- [테스트·미해결 과제](docs/PENDING_ISSUES.md)
- [다국어 지원](docs/LOCALIZATION_GUIDE.md)
- [서명키 교체·복구](docs/SIGNING_KEY_ROTATION_RUNBOOK.md)
- [배포·실기기 검증 기록](docs/PLAY_OPTIMIZATION_2026_12_24.md)
- [아이콘 원본과 디자인](docs/icons/README_ICON_PACK.md)

</details>

---

[Apache License 2.0](LICENSE) · [이전 README 백업](docs/archive/readme/2026-12-30/백업기록.md)
