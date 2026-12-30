<p align="right"><a href="README.md">한국어</a> · <strong>English</strong></p>

<p align="center">
  <img src="docs/readme/hero-en.svg" alt="Slivue · Stay in the moment. Reply from the edge. A brand graphic of notifications and a sliding edge rail" width="1200" />
</p>

<p align="center">
  <strong>Read notifications and reply over the screen you're using.</strong><br />
  Slivue brings recent Android notifications together in a panel at the edge of your screen.
</p>

<p align="center">
  <a href="https://github.com/DevDooly/Slivue/releases/latest"><strong>Latest APK ↗</strong></a>
  &nbsp; · &nbsp;
  <a href="docs/PLAY_CLOSED_TEST_GUIDE.md">Play testing</a>
  &nbsp; · &nbsp;
  <a href="https://github.com/DevDooly/Slivue/issues">Feedback</a>
</p>

<p align="center"><sub>Android 8.0+ &nbsp; / &nbsp; KO · EN &nbsp; / &nbsp; Free · Open source</sub></p>

---

## Stay with what you're doing

<table>
  <tr>
    <td width="50%"><h3>See it together</h3><p>Swipe the edge handle to see recent notifications and conversations. Use Android Back to close the keyboard and panel in stages.</p></td>
    <td width="50%"><h3>Reply right here</h3><p>When a notification supports replies, send one from the panel. Your sent reply appears in the same conversation card.</p></td>
  </tr>
  <tr>
    <td><h3>Keep what matters</h3><p>Exclude apps or filter keywords to tidy up your panel. Filters change Slivue's display, not messages or notifications in the original app.</p></td>
    <td><h3>Make it yours</h3><p>Adjust the handle's side and size, panel width, fonts, and edge lighting. On Galaxy, open the panel with a Good Lock gesture too.</p></td>
  </tr>
</table>

<details>
<summary><strong>See the app — notification panel and settings</strong></summary>

<br />
<p align="center">
  <img src="docs/google-play/screenshots/en-US/panel-1.3.30.png" alt="Slivue notification panel with synthetic messages and a reply action" width="260" />
  &nbsp;
  <img src="docs/google-play/screenshots/en-US/settings-1.3.30.png" alt="Slivue settings with handle, permissions, and privacy controls" width="260" />
</p>

These public demo screenshots show a **v1.3.30 local Play candidate with synthetic notifications**. They do not represent every screen in the latest release. Appearance varies by device, theme, and settings. The header is a brand illustration of the panel and edge interaction.

</details>

## Get started

**To install now, get `Slivue-vX.Y.Z.apk` from [GitHub Releases](https://github.com/DevDooly/Slivue/releases/latest).** Existing direct-distribution users should update through the same distribution.

1. Open Slivue and read the notification-access disclosure.
2. Follow the guidance for **notification access, display over other apps, and notification permission** needed by the features you use. Press Back to return from Android's permission screen.
3. Turn on **Screen edge handle**, then swipe it to open your panel.

Quick replies require a reply action in the original notification. Device battery policies and full-screen apps can affect display and background operation.

<details>
<summary>APK integrity and installation permissions</summary>

Compare the downloaded APK's SHA-256 with the accompanying `.sha256` file in the release.

```powershell
Get-FileHash .\Slivue-vX.Y.Z.apk -Algorithm SHA256
```

The direct distribution opens Android's installer when you choose an in-app update. Its **Install unknown apps** permission is separate from the permissions needed for notification features. If installation is blocked, check the device's security notice and the file's source first.

</details>

### GitHub or Google Play?

| | GitHub direct distribution | Google Play distribution |
| --- | --- | --- |
| Install or join | [Latest APK](https://github.com/DevDooly/Slivue/releases/latest) | [Closed-test guide — Korean](docs/PLAY_CLOSED_TEST_GUIDE.md); registration and opt-in are required. |
| Updates | GitHub release check and APK installation | Play Store |
| Fonts and backup | Local fonts, optional Google Fonts, settings backup possible | Local fonts; rules exclude cloud and device-to-device backup |
| Application ID | `com.devdooly.notificationedge` | `com.devdooly.slivue` |

The distributions install as **separate apps**. Settings, data, and permissions do not transfer automatically. Test access is separate from a public Play release; see the dated [release checklist — Korean](docs/GOOGLE_PLAY_SUBMISSION_CHECKLIST.md) for recorded progress.

### Open with a Galaxy gesture

In One Hand Operation+, select **Home screen shortcuts → Open Slivue notification panel**. If it is missing, launch Slivue once and check again. This is different from the ordinary app-launch action; labels can vary by device language.

For unwanted automatic PiP transitions, review **Pause video before opening the panel**. It does not prevent PiP in every video app or launch path. [Good Lock setup guide — Korean](docs/Samsung_Edge_Integration_Guide.md)

## How are notifications handled?

- **Display, grouping, and filtering happen on your device.** When you send a quick reply, Slivue passes it to the original app's notification action.
- **Notification history stays in memory.** Settings and imported fonts are stored separately in internal storage. Stopping, withdrawing consent, or clearing Slivue's memory history does not delete messages in the original app.
- **You control processing.** Stop the services or withdraw consent in Slivue, or revoke notification access in Android.

The Play build has no internet permission, self-managed APK updates, online fonts, or raw diagnostic export. The direct build uses network access for updates and optional font downloads. These distributions have different processing scopes. Neither includes ads, tracking SDKs, or in-app purchases.

[Play privacy policy](https://devdooly.github.io/Slivue/privacy/en.html) · [Korean policy](https://devdooly.github.io/Slivue/privacy/ko.html) · Contact **vmdooly@gmail.com**

## Build with us

Share problems or ideas in [GitHub Issues](https://github.com/DevDooly/Slivue/issues). Include your device model, Android version, and steps to reproduce. Hide private conversations, verification codes, and account details.

<details>
<summary><strong>Development and documentation</strong></summary>

Kotlin · Jetpack Compose · DataStore / JDK 17 · Android SDK 36

```bash
git clone https://github.com/DevDooly/Slivue.git
cd Slivue
./gradlew assembleDirectDebug
```

On Windows, use `gradlew.bat`. Set the Android SDK path in `local.properties` and keep release signing secrets out of the repository.

Project guides are currently in Korean:

- [Architecture and development](docs/DEVELOPMENT_REFERENCE.md)
- [Testing and open issues](docs/PENDING_ISSUES.md)
- [Localization](docs/LOCALIZATION_GUIDE.md)
- [Signing-key rotation and recovery](docs/SIGNING_KEY_ROTATION_RUNBOOK.md)
- [Release and device verification](docs/PLAY_OPTIMIZATION_2026_12_24.md)
- [Original icon assets and design](docs/icons/README_ICON_PACK.md)

</details>

---

[Apache License 2.0](LICENSE) · [Previous README backup — Korean](docs/archive/readme/2026-12-30/백업기록.md)
