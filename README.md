# CleanRec — 오버레이 없는 안드로이드 화면 녹화기

이 프로젝트는 Android `MediaProjection` API를 사용하여 화면 공유 권한을 얻고, **다른 앱 위 오버레이(`SYSTEM_ALERT_WINDOW`)를 전혀 띄우지 않고** 백그라운드에서 녹화한 뒤, **앱에 다시 들어가서 녹화를 중지**하는 네이티브 Kotlin + Jetpack Compose 앱입니다.

## 주요 설계 사양
- **패키지명**: `com.cleanrec.screenrecorder`
- **해상도 / 프레임**: 1080 × 1920 (FHD) / 30fps / 8Mbps
- **저장 위치**: `Movies/CleanRec/REC_yyyyMMdd_HHmmss.mp4`
- **오버레이 없음**: `SYSTEM_ALERT_WINDOW` 권한 미사용
- **앱 내부 중지**: `android:launchMode="singleTop"`으로 앱 복귀 시 즉시 `녹화 중지 및 저장` 버튼 표시

## APK 파일 만드는 방법 2가지

### 방법 1. GitHub Actions로 PC 설치 없이 APK 받기 (가장 간편)
1. 이 ZIP 압축을 풀고 GitHub 새 저장소(Repository)에 업로드합니다.
2. 저장소의 **Actions** 탭에서 **Build Android APK** 워크플로우가 완료될 때까지 약 2분 기다립니다.
3. 완료된 실행 화면 하단 **Artifacts**에서 `screenrecorder-debug-apk`를 다운로드하고 압축을 풀면 `app-debug.apk`를 얻을 수 있습니다.

### 방법 2. Android Studio에서 직접 APK 빌드
1. Android Studio에서 압축을 푼 폴더를 엽니다.
2. Gradle 동기화 완료 후 상단 메뉴 **Build > Build Bundle(s) / APK(s) > Build APK(s)**를 클릭합니다.
3. `app/build/outputs/apk/debug/app-debug.apk` 파일을 안드로이드 폰에 설치합니다.
