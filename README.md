# Skill Club Academy — Android App

Native Android application for [Skill Club Sport Academy](https://www.skillclubsportacademy.com/), a premier swimming academy based in Dubai/Sharjah, UAE.

## Tech Stack

| Layer | Technology |
|-------|------------|
| Language | Kotlin |
| UI | Jetpack Compose + Material 3 |
| Architecture | MVVM + Repository |
| Navigation | Jetpack Navigation (single-activity) |
| Networking | Retrofit + OkHttp + Gson |
| Images | Coil |
| DI | Hilt |
| Min SDK | 24 |
| Target SDK | 35 |

## Features

- **Splash screen** with animated logo fade-in
- **Bottom navigation** — Home, Courses, Branches, Gallery, Contact
- **Home** — hero banner, CTAs, about section, animated stats, why-choose-us cards, branch/course previews, testimonials carousel, newsletter
- **Courses** — full course list with WebView detail pages
- **Branches** — branch cards with Google Maps and detail WebViews
- **Gallery** — staggered grid loaded from the academy website with pinch-to-zoom fullscreen
- **Contact** — phone, email, location, WhatsApp, social links, embedded enquiry form
- **Reusable WebView** screen with loading indicator and back-stack handling
- **WhatsApp FAB** on all screens
- **Pull-to-refresh** on Home and Courses
- **Offline handling** with retry UI
- **Dark mode** support
- **Shimmer placeholders** for async images
- **Portrait-only** orientation

## Project Structure

```
com.skillclubacademy/
├── data/
│   ├── model/
│   ├── remote/
│   └── repository/
├── di/
├── navigation/
├── ui/
│   ├── branches/
│   ├── components/
│   ├── contact/
│   ├── courses/
│   ├── gallery/
│   ├── home/
│   ├── main/
│   ├── splash/
│   ├── theme/
│   └── webview/
├── MainActivity.kt
└── SkillClubApplication.kt
```

## Prerequisites

- [Android Studio](https://developer.android.com/studio) Ladybug (2024.2.1) or newer
- JDK 17
- Android SDK 35

## Setup

1. **Clone or open the project**
   ```bash
   cd skill-club-academy
   ```

2. **Create `local.properties`** (Android Studio does this automatically):
   ```properties
   sdk.dir=C\:\\Users\\YOUR_USER\\AppData\\Local\\Android\\Sdk
   ```

3. **Sync Gradle** — Open the project in Android Studio and click **Sync Project with Gradle Files**.

4. **Run on device/emulator**
   - Connect a device with USB debugging, or start an emulator (API 24+)
   - Click **Run** or:
     ```bash
     ./gradlew assembleDebug
     ```

## Build Variants

| Command | Output |
|---------|--------|
| `./gradlew assembleDebug` | Debug APK (`com.skillclubacademy.debug`) |
| `./gradlew assembleRelease` | Signed release APK (minified) |
| `./gradlew installDebug` | Install debug build on connected device |
| `./gradlew test` | Run all unit tests |

## Release Signing

Release builds are signed automatically when `keystore.properties` is present at the project root.

1. **Generate a release keystore** (one-time):
   ```bash
   mkdir release
   keytool -genkeypair -v \
     -keystore release/skill-club-academy-release.jks \
     -alias skillclub \
     -keyalg RSA -keysize 2048 -validity 10000 \
     -storetype JKS
   ```

2. **Create `keystore.properties`** from the example:
   ```bash
   cp keystore.properties.example keystore.properties
   ```

3. **Edit `keystore.properties`** with your keystore path and passwords:
   ```properties
   storeFile=release/skill-club-academy-release.jks
   storePassword=your_keystore_password
   keyAlias=skillclub
   keyPassword=your_key_password
   ```

4. **Build the release APK**:
   ```bash
   ./gradlew assembleRelease
   ```
   Output: `app/build/outputs/apk/release/app-release.apk`

> `keystore.properties` and `*.jks` files are gitignored. Never commit signing credentials.

## Unit Tests

Tests live under `app/src/test/` and cover repositories, the gallery HTML parser, and ViewModels.

| Test class | Coverage |
|------------|----------|
| `GalleryParserTest` | HTML image extraction and filtering |
| `CourseRepositoryTest` | Course list and detail URLs |
| `BranchRepositoryTest` | Branch list and detail URLs |
| `HomeRepositoryTest` | Stats, testimonials, previews |
| `GalleryRepositoryTest` | Online/offline fetch behaviour |
| `HomeViewModelTest` | Loading, offline error, newsletter validation |
| `CoursesViewModelTest` | Course list loading |
| `GalleryViewModelTest` | Gallery load success/failure |

Run tests:
```bash
./gradlew test
```

View the HTML report:
`app/build/reports/tests/testDebugUnitTest/index.html`

## Branding

| Token | Value |
|-------|-------|
| Primary | `#003580` |
| Accent/Gold | `#C9A84C` |
| Background | `#F4F7FA` |
| App name | Skill Club Academy |
| Logo | `app/src/main/res/drawable/sca_logo.png` (official SCA logo) |

## Notes

- The official SCA logo is bundled locally for the splash screen and launcher icon (gold logo on deep blue `#003580` background).
- Gallery images are parsed from the live website HTML via Jsoup.
- Course and branch detail pages load the official academy URLs in an in-app WebView.
- No API keys are required; all content is loaded from public URLs.
- Internet permission is required for gallery, images, and WebView content.

## License

Proprietary — Skill Club Sport Academy.
