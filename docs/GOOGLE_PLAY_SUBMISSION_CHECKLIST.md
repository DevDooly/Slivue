# Slivue Google Play 제출·공개 출시 점검표

기준일은 **2026-12-24**다. **1.3.31(161)의 비공개 Alpha 심사가 끝났으며, Console에서 12월 24일 오후 5:26 게시·선택한 테스터에게 제공 중을 확인했다.** 내부 테스트도 제공 중이다. 정식 프로덕션은 비활성이고, 대시보드의 실제 비공개 테스트 참여자는 **0명**이다. 과거 준비 문서의 미실행 상태보다 이 점검표와 [당일 등록 기록](PLAY_REGISTRATION_PROGRESS_2026_12_24.md)을 우선한다.

## 1. 현재 배포 상태

| 구분 | 확인한 상태 | 남은 일 |
| --- | --- | --- |
| 앱·계정 | DevDooly의 `com.devdooly.slivue` 앱 생성과 실제 AAB 연결 완료 | 실제 Console에 추가 계정 확인 요청이 생기면 처리 |
| 내부 테스트 | 1.3.31(161) 제공 중, 실제 Play 설치본으로 삼성 Android 13 시험 완료 | 다음 버전으로 제거 없는 Play 업데이트 시험 |
| 비공개 Alpha | 1.3.31(161) 출시 2 승인·게시, 선택한 테스터에게 제공 중 | 실제 테스터 모집·등록·참여와 사용 의견 수집 |
| 테스트 대상 목록 | `Slivue 개발자 내부 테스트` 목록 1명 선택 | 등록 인원과 실제 참여 인원을 구분. 개발자 계정은 현재 내부 테스트 참여 상태 |
| 프로덕션 | 비활성, 신청 버튼 사용 불가 | **12명 이상이 최근 14일 동안 연속으로 비공개 참여**한 뒤 액세스 신청 |
| 다음 기술 후보 | 1.3.32(162)의 Play R8 최적화 준비 중 | 최종 산출물·회귀·실제 Play 업데이트·내부 검증 후 Alpha 승급 판단 |

사용자는 현재 테스터 **모집 전**이라고 확인했다. 이메일을 목록에 등록하는 것만으로 참여가 완료되지 않는다. 내부 테스트 참여자는 내부 테스트를 나간 뒤 비공개 테스트에 별도로 참여해야 한다. [Google 테스트 트랙 안내](https://support.google.com/googleplay/android-developer/answer/9845334?hl=ko)

## 2. 확정한 제품·운영 정보

| 항목 | 실제 적용·확인한 내용 |
| --- | --- |
| 앱 이름·개발자 | Slivue / DevDooly |
| 지원·개인정보 문의 | `vmdooly@gmail.com` |
| Play 패키지 | `com.devdooly.slivue` |
| 기존 직접 배포판 | `com.devdooly.notificationedge` 및 기존 서명·업데이트 경로 유지 |
| 요금·광고·계정 | 무료, 광고·인앱 구매·앱 계정 생성 없음 |
| 언어 | 한국어·영어 앱 및 스토어 소개 |
| Alpha 국가 | 한국·미국·캐나다·영국·호주·뉴질랜드 |
| 대상 연령 | 13~15세·16~17세·18세 이상. 어린이 대상 앱 아님 |
| 콘텐츠 등급 | IARC 설문 완료, 한국·일반 등급 3세 이상 등 지역별 결과 확인. 대상 연령과 별개 |
| 정책 시행일 | 사용자 채택 확정본 2026-11-23 |
| 공개 정책 | [한국어](https://devdooly.github.io/Slivue/privacy/ko.html) · [영어](https://devdooly.github.io/Slivue/privacy/en.html) |
| FGS 시연 | [공개 시연 페이지](https://devdooly.github.io/Slivue/review/) — 합성 알림을 쓴 로컬 Play 후보 160 시연임을 명시 |

두 설치판은 별도 앱이다. 기존 GitHub판의 데이터·권한을 Play판으로 자동 이전하지 않는다. Kotlin namespace·데이터 저장키·테마·외부 인텐트 식별자·기존 릴리스와 APK 이름도 유지한다.

## 3. 완료한 준비와 증거

- [x] 앱 생성·패키지 연결·독립 업로드 키 등록과 Google Play 앱 서명을 구분했다. 실제 설치본의 Google 서명과 설치 관리자를 대조했다.
- [x] Play/direct 빌드를 분리하고 Play 산출물의 자체 APK 설치 권한·제공자·직접 업데이터·다운로드 글꼴을 제외했다.
- [x] 사용자가 한·영 최종 정책·시행일·공개 주소를 채택했다. 12월 24일 두 공개 주소의 HTTP 200과 승인 원본 해시 일치를 재확인했다.
- [x] 실제 Play 161 APK 내부의 한·영 정책 자산이 각각 승인본과 같은 해시였다.
- [x] 한·영 스토어 필수 정보·언어별 스크린샷·아이콘·대표 이미지를 저장했다. 스크린샷과 시연은 로컬 후보에서 촬영한 범위를 유지한다.
- [x] 광고·앱 접근·대상 연령·IARC·데이터 보안·판매자 상태·포그라운드 서비스 등 필수 설정 12단계의 차단을 해소했다.
- [x] `specialUse → 기타`에 사용자 활성 핸들·라이팅의 지속 표시·중단 영향·사용자 통제와 권한 조건을 설명하고 시연 URL을 저장했다.
- [x] 161 표준 빌드·제출 준비 검사, 전체 단위 검사 695개, APK/AAB 서명 검사를 통과했다. [답장 수정 검증](QUICK_REPLY_DEVICE_TEST_2026_12_24.md)
- [x] [v1.3.31 태그 CI](https://github.com/DevDooly/Slivue/actions/runs/51533519619)의 테스트·회전 서명·API 26/35 직접 배포판 업데이트·GitHub 게시가 성공했다.
- [x] 실제 Play 161을 삼성 기기에 설치하고 단일 답장·같은 문장 두 번·알림 재게시·중지·재개를 검증했다.
- [x] Alpha 161 심사 승인·게시와 선택 테스터 제공을 실제 Console에서 확인했다.

최종 정책 한국어 SHA-256은 `90b618bac50f46e1f92a1f2d5d8789c831e32a7235b53571c0634a78b7a1bd08`, 영어는 `0d90278a3db0b7a5f630588557aa661929e33959981ee8a77394d5fb040323b7`이다. 법률 검토나 모든 향후 버전 검증을 대신하는 증거는 아니다.

## 4. 실제 기기 검증의 범위

| 범위 | 확인 결과와 한계 |
| --- | --- |
| 첫 고지·권한 | 실제 Play 160에서 거절·허용·철회·복귀·최초 리스너 연결을 시험했다. 161 재설치 후 재동의·필수 권한 재허용과 서비스 복구를 확인했다. |
| 답장 | 실제 Play 161 + 합성 RemoteInput 알림에서 1회 수신·1행, 같은 문장 2회 수신·2행, 재게시 후 행 수 보존을 확인했다. |
| 사용자 중지·재개 | 기능 서비스 2 → 0 → 2와 원앱 활성 알림 재수신을 확인했다. 메시지는 메모리 전용이다. |
| 언어·정책·기본 조작 | 실제 Play 160의 한영 UI·정책·뒤로가기 등과 161의 한국어 최종 상태를 확인했다. |
| 실제 설치 | 161의 설치 관리자 `com.android.vending`, Google 앱 서명, 버전·정책 자산을 확인했다. |
| 일반 업데이트 | 161은 데이터 유지 제거 후 정상 Play 재설치를 거쳤다. **제거 없는 Play 업데이트와 전체 설정 보존은 아직 미검증**이다. |
| SDK·16KB | target API 36·기존 ELF/APK ZIP 정렬 검사는 통과했다. **16KB 페이지 기기의 실제 실행·OEM 클라우드/D2D 복원은 별도**다. |
| 다른 기기·실제 메신저 | 삼성 Android 13 한 대·합성 알림 결과를 모든 제조사·OS나 실제 메신저 계정 간 전송으로 확대하지 않는다. |

자료는 Git 제외 `app/build/play-device-2026-12-24/`에 보관한다. 개인 알림 덤프·테스터 계정·서명 비밀을 공개 저장소에 넣지 않는다. [실제 설치 기록](PLAY_STORE_DEVICE_TEST_2026_12_24.md)과 [161 재시험](QUICK_REPLY_DEVICE_TEST_2026_12_24.md)을 함께 참고한다.

## 5. 데이터 보안·권한 유지 조건

Console의 데이터 보안에는 수집·공유 `아니요`가 저장돼 있다. 정적 감사와 실제 기능 대조에서는 다음을 확인했다. Alpha 승인이 향후 기능 변경까지 자동 승인하는 것은 아니다.

- 알림·답장은 메모리에서, 설정·사용자 글꼴은 내부 저장소에서 처리한다. 동의 기록은 비백업 위치에 있다.
- Play manifest의 `INTERNET`·광고 ID·자체 APK 설치 권한이 없고 광고·분석·로그인·다운로드 글꼴 SDK를 제외했다. Google 배포 보호 기능과 외부 앱 호출은 별도로 구분한다.
- 빠른 답장은 사용자가 입력한 내용을 원래 알림의 `PendingIntent`로 전달한다. 로컬 처리와 사용자 요청 전달의 구분을 고지·정책·실제 시험에 맞춰 유지한다.
- 알림 접근·오버레이·알림 보내기는 서로 다른 OS 권한이다. 앱 내부 명시적 동의와 실제 OS 권한을 함께 확인하고 중지·철회를 외부 실행·부팅으로 우회하지 않는다.
- Play의 클라우드/D2D 제외 규칙을 검사했지만 모든 제조사 복원 결과까지 실측하지 않았다.
- 외부 정책·스토어·메일 이동에 알림 내용을 추가 전달하지 않는다. 광고·분석·계정·동기화·통신을 추가하면 배포 전에 고지·정책·신고를 다시 대조한다.

용어와 예외는 [데이터 보안 정의](https://support.google.com/googleplay/android-developer/answer/10787469?hl=ko), [사용자 데이터 정책](https://support.google.com/googleplay/android-developer/answer/10144311?hl=ko), [FGS 신고](https://support.google.com/googleplay/android-developer/answer/13392821?hl=ko)를 따른다. 실제 전송·제조사 복원의 미확인 결과를 만들어 채우지 않는다.

## 6. 남은 작업 순서

1. **테스터 모집·등록:** 실제 참여할 Google Play 계정을 받아 비공개 목록에 등록한다. 현재는 모집 전이다. [참여 안내와 기록 양식](PLAY_CLOSED_TEST_GUIDE.md)을 사용한다.
2. **참여·사용·의견 기록:** 참여자가 직접 동의하고 실제 사용하도록 안내한다. 대시보드 참여 인원·연속 기간과 익명화한 의견·수정·재검증을 기록한다. 현재 실제 참여자는 0명이다.
3. **Play 최적화·회귀:** 준비 중인 162의 실제 Play R8 경로, 난독화 후 금지 코드 검사, 최종 산출물·정책·서명·단위 검사·API 35/36 표시를 검증한다. 진행 중 항목을 완료 처리하지 않는다.
4. **실제 Play 업데이트:** 내부 테스트에서 161 → 다음 후보를 제거 없이 업데이트하고 UID·최초 설치 시각·Google 서명·설치 관리자·동의·설정·권한·기능을 확인한 뒤 Alpha 승급을 판단한다.
5. **기기·진단 보강:** 사전 출시 보고서·충돌·ANR·16KB 실제 실행과 기기별 표시 권고를 검토한다. 정렬 검사나 직접 배포판 CI를 실제 Play 시험으로 대체하지 않는다.
6. **서명 복구 준비:** 이동 가능한 업로드 키 백업과 다른 환경 복구를 확인한다. Windows 사용자에 묶인 DPAPI 파일 복사만으로 완료 처리하지 않는다. 소유자가 정한 안전한 비밀 저장소를 사용한다.
7. **프로덕션 액세스:** 실제 최소 12명·연속 14일과 충분한 시험 기록을 확인하고 설문에 사실대로 답한다. 현재는 신청 불가다. [공식 요건](https://support.google.com/googleplay/android-developer/answer/14151465?hl=ko)
8. **공개 출시:** 액세스 승인 후 최종 후보·국가·운영 정보·정책·진단을 재확인해 프로덕션 심사·출시를 진행한다. Alpha 게시일을 정식 출시일로 기록하지 않는다.

## 7. 후보 생성과 비밀 관리

```powershell
# 기술 검증용 Play 산출물
.\gradlew.bat testPlayDebugUnitTest lintPlayRelease bundlePlayRelease
node scripts/verify-play-artifact.mjs app/build/outputs/bundle/playRelease/app-play-release.aab

# 확정 정책·운영 정보·업로드 키를 현재 프로세스에 설정한 뒤 실행
.\gradlew.bat verifyPlaySubmissionReady
.\gradlew.bat preparePlaySubmission
```

표준 소스 검증은 `testDebugUnitTest compileDebugKotlin lintRelease assembleRelease`다. 실제 후보는 `preparePlaySubmission`의 이번 성공 결과와 SHA-256으로 고정한다. 이전 성공 파일이 있어도 `latest-attempt.json`의 이번 시도가 `not_ready`이면 제출에 쓰지 않는다.

공개 운영 정보는 `PLAY_DEVELOPER_NAME`, `PLAY_SUPPORT_EMAIL`, `PLAY_PRIVACY_POLICY_URL`이며 업로드 비밀은 `PLAY_UPLOAD_STORE_FILE`, `PLAY_UPLOAD_STORE_PASSWORD`, `PLAY_UPLOAD_KEY_ALIAS`, `PLAY_UPLOAD_KEY_PASSWORD`다. 실제 채택한 최종 정책을 검사한 프로세스에서만 `PLAY_POLICY_APPROVED=true`를 사용한다. 암호·개인키를 채팅·문서·커밋에 쓰지 않는다.

미서명 기술 후보는 업로드 키 네 항목을 모두 비운다. 일부만 설정하면 release 생성이 거절돼야 한다. 최종 준비는 정책 전문·시행일·운영 정보·예상 인증서·AAB 전체 본문 서명을 검사한다. 로컬 게이트를 통과해도 Console 심사·프로덕션 접근이 자동 완료되지는 않는다.

| 161 고정 증거 | 값 |
| --- | --- |
| 제출 AAB | `Slivue-play-1.3.31-upload-signed.aab`, 11,134,356바이트 |
| 제출 AAB SHA-256 | `5c7a9e9800dc045bc98aed6d9cb869efa165bb7e7e38db44ac6a7290c761e467` |
| 업로드 인증서 SHA-256 | `0c18975a335f473742ec82dac3b09c17f1715a3deb99a0acacf06f23769707da` |
| 실제 Google 앱 서명 SHA-256 | `1980ed9cd761060de1130ec0db20b3bb45bd596be477908113963677cc546d48` |
| 실제 설치 APK SHA-256 | `14390b4bcf641948ceb6d653ee7c5197c3d66308872f9566c0d418ccb20152a9` |
| Alpha 출시 | 출시 2, 2026-12-24 17:26 게시·선택 테스터 제공 |

이전 11월 23일의 로컬 준비는 [초기 준비 보고서](GOOGLE_PLAY_PREPARATION_REPORT.md), 실제 앱 등록은 [11월 27일 기록](PLAY_REGISTRATION_PROGRESS_2026_11_27.md)에 남아 있다. 현재 상태와 과거 관찰을 섞지 않는다.
