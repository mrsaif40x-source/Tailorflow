# TailorFlow (Android Native — Kotlin/XML)

TailorFlow অ্যাপের ৫টি Auth স্ক্রিন এখানে বানানো হয়েছে:

- **Flash Screen** — `SplashActivity` + `activity_splash.xml`
- **Login** — `LoginActivity` + `activity_login.xml`
- **Sign Up** — `SignupActivity` + `activity_signup.xml`
- **Forgot Password** — `ForgotPasswordActivity` + `activity_forgot_password.xml`
- **Verify OTP** — `VerifyOtpActivity` + `activity_verify_otp.xml`

নেভিগেশন ফ্লো: Splash → Login → (Sign Up / Forgot Password → Verify OTP)।

## লোকালি (Android Studio) রান করার নিয়ম

1. প্রজেক্ট ফোল্ডারটি Android Studio (Hedgehog বা নতুন) দিয়ে **Open** করুন।
2. Gradle sync শেষ হওয়া পর্যন্ত অপেক্ষা করুন (প্রথমবার ইন্টারনেট লাগবে, dependency ডাউনলোডের জন্য)।
3. উপরে ডিভাইস/এমুলেটর সিলেক্ট করে ▶ **Run** চাপুন।

> এই প্রজেক্টে `gradlew` wrapper jar কমিট করা নেই (বাইনারি ফাইল), তাই প্রথমবার Android Studio ওপেন করলে ও নিজে থেকেই wrapper জেনারেট করে দেবে। চাইলে টার্মিনালেও করতে পারেন:
> ```bash
> gradle wrapper --gradle-version 8.7
> ```

## GitHub দিয়ে বিল্ড করার প্রসেস (GitHub Actions দিয়ে APK)

এই রিপোতে `.github/workflows/android-build.yml` নামে একটা CI workflow দেওয়া আছে যেটা প্রতিটা push-এ স্বয়ংক্রিয়ভাবে debug APK বানিয়ে দেয়।

### ধাপে ধাপে:

1. **GitHub-এ নতুন রিপো বানান** (github.com → New repository), নাম দিন যেমন `TailorFlow`।
2. এই পুরো ফোল্ডারটা push করুন:
   ```bash
   cd TailorFlow
   git init
   git add .
   git commit -m "Initial commit: TailorFlow auth screens"
   git branch -M main
   git remote add origin https://github.com/<your-username>/TailorFlow.git
   git push -u origin main
   ```
3. Push করার সাথে সাথেই GitHub-এর **Actions** ট্যাবে গিয়ে দেখবেন `Android CI Build` workflow অটো রান হচ্ছে।
4. বিল্ড শেষ হলে (প্রায় ২-৪ মিনিট), সেই workflow run-এর পেজে নিচে **Artifacts** সেকশনে `tailorflow-debug-apk` নামে zip পাবেন — ওটাই আপনার `app-debug.apk`।
5. ডাউনলোড করে ফোনে ইনস্টল করলেই অ্যাপ চলবে।

### workflow-টা যা করে (সংক্ষেপে)

```yaml
on: push, pull_request, workflow_dispatch   # main branch-এ push হলেই ট্রিগার হয়
steps:
  - checkout code
  - JDK 17 সেটআপ
  - Gradle 8.7 সেটআপ (gradle/actions/setup-gradle)
  - gradle assembleDebug চালিয়ে APK বানানো
  - APK-টা artifact হিসেবে আপলোড করা
```

### নিজে থেকে আরেকটা Run ট্রিগার করতে চাইলে

GitHub রিপোর **Actions → Android CI Build → Run workflow** বাটনে ক্লিক করলেই ম্যানুয়ালি রান হবে (`workflow_dispatch` এর কারণে)।

## Release APK (সাইনড, Play Store-এ দেওয়ার মতো)

এখন রিপোতে `.github/workflows/android-release.yml` নামে দ্বিতীয় workflow-ও আছে, যেটা সাইনড (signed) release APK বানায় এবং GitHub-এ একটা **Release** হিসেবে পাবলিশ করে দেয়। এটা ট্রিগার হয় যখন আপনি `v1.0.0` স্টাইলের একটা **tag** push করেন, অথবা Actions ট্যাব থেকে ম্যানুয়ালি রান করেন।

### ধাপ ১: একটা keystore বানান (একবারই করতে হয়)

আপনার কম্পিউটারে JDK ইনস্টল থাকলে টার্মিনালে:

```bash
keytool -genkeypair -v -keystore release.keystore.jks \
  -alias tailorflow -keyalg RSA -keysize 2048 -validity 10000
```

এটা কিছু প্রশ্ন করবে (নাম, org, পাসওয়ার্ড ইত্যাদি) — মনে রাখার মতো একটা storePassword ও keyPassword দিন। শেষে `release.keystore.jks` ফাইলটা তৈরি হবে।

> ⚠️ এই ফাইলটা **কখনো GitHub-এ commit করবেন না** — এটা হারালে বা কারো হাতে গেলে অ্যাপের সিগনেচার নিরাপদ থাকবে না। নিজের কম্পিউটারে নিরাপদ জায়গায় ব্যাকআপ রাখুন।

### ধাপ ২: keystore-টাকে base64 করে GitHub Secrets-এ দিন

```bash
base64 -i release.keystore.jks | tr -d '\n' > keystore_base64.txt
```

GitHub রিপোতে যান: **Settings → Secrets and variables → Actions → New repository secret** — এই ৪টা secret বানান:

| Secret নাম | মান |
|---|---|
| `ANDROID_KEYSTORE_BASE64` | `keystore_base64.txt` ফাইলের পুরো কন্টেন্ট |
| `KEYSTORE_PASSWORD` | keystore বানানোর সময়ের storePassword |
| `KEY_ALIAS` | `tailorflow` (উপরের কমান্ডে যা দিয়েছেন) |
| `KEY_PASSWORD` | keyPassword |

### ধাপ ৩: একটা version tag push করুন

```bash
git tag v1.0.0
git push origin v1.0.0
```

Push হওয়ার সাথে সাথে `Android Release Build (Signed)` workflow রান হবে, `gradle assembleRelease` দিয়ে সাইনড APK বানাবে, এবং **Releases** ট্যাবে `v1.0.0` নামে একটা রিলিজ তৈরি করে সেখানে `app-release.apk` অ্যাটাচ করে দেবে — সরাসরি ওখান থেকেই ডাউনলোড করা যাবে।

### কীভাবে কাজ করে

- `app/build.gradle.kts`-এ একটা conditional `signingConfigs.release` যোগ করা আছে যা `KEYSTORE_PATH`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD` — এই environment variable গুলো থেকে মান নেয়।
- এই env var গুলো লোকালি না থাকলে release build **unsigned** হয়ে বিল্ড হবে (এরর দেবে না) — তাই secrets ছাড়াই লোকালি `gradle assembleRelease` চালানো যাবে টেস্টের জন্য।
- CI-তে workflow প্রথমে base64 secret decode করে একটা `.jks` ফাইল বানায়, env var হিসেবে পাস করে, বিল্ড শেষে সেই ফাইলটা মুছে ফেলে (রানারে কোনো ট্রেস থাকে না)।

## প্রজেক্ট স্ট্রাকচার

```
TailorFlow/
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/tailorflow/app/
│       │   ├── SplashActivity.kt
│       │   ├── LoginActivity.kt
│       │   ├── SignupActivity.kt
│       │   ├── ForgotPasswordActivity.kt
│       │   └── VerifyOtpActivity.kt
│       └── res/
│           ├── layout/  (5 screen + 2 reusable include layout)
│           ├── drawable/ (gradients, icons)
│           └── values/  (colors, strings, themes)
├── .github/workflows/android-build.yml
├── build.gradle.kts
└── settings.gradle.kts
```

## কালার প্যালেট

| নাম | Hex |
|---|---|
| Navy Dark | `#0A1428` |
| Navy Mid | `#0D1B32` |
| Gold | `#E8B23D` |
| Gold Light | `#F6D573` |
| Gold Dark | `#C9911F` |
