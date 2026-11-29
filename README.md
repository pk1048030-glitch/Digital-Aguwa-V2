# Digital Aguwa (Android demo)

**Prototype only — not suitable for real users or personal data.** Accounts and profiles are held in memory, are lost when the app process or activity is recreated, and are not synchronized. Login and PINs are demo UI, not security. The sample profiles are fictional. The matching score is an illustration based only on location fields, not AI or a compatibility assessment. Hindi translation is incomplete.

## Build and test

Use Android Studio with JDK 17, Android SDK Platform 36, Build Tools 36.0.0 and Gradle 9.3.1. Open the project or run:

```sh
gradle :app:assembleDebug :app:assembleRelease :app:testDebugUnitTest :app:lintDebug
```

No API key or custom debug keystore is required. The release APK is unsigned by default. To sign it, supply all four environment variables `KEYSTORE_PATH`, `STORE_PASSWORD`, `KEY_ALIAS`, and `KEY_PASSWORD` in a secure build environment. Never commit the keystore or passwords. A signed APK alone does not make this demo production-ready.

GitHub Actions runs the build, unit tests and lint on pushes and pull requests, and uploads a **debug demo APK** as a workflow artifact. It does not publish to Google Play or create a production release.

For demo access use `9631252114` / `password`, or create a temporary account. Never use a real password. Registration currently saves only name, phone and password in memory; other fields are not saved.

## Before any public production release

Replace demo authentication and PINs with server-side authentication and authorization; add durable encrypted storage, consent, access controls, abuse protection, privacy policy and account deletion; remove or replace sample data; validate legal age and applicable regulations; implement real verification and audit logs; complete localization and accessibility testing; and test signed builds on real devices. Any AI integration needs an authenticated backend, consent, data-minimization and appropriate safeguards. Do not embed API keys in an APK. Use a unique application ID and production signing key before distributing through an app store.

## Downloading the demo APK

A downloadable, debug-signed demo APK is published under [GitHub Releases](../../releases). Open the latest **demo prerelease** and download `Digital-Aguwa-demo-debug.apk` from **Assets**. Android may ask for permission to install apps from your browser or file manager. If an older build has a different signing key, Android may reject the update; uninstalling it removes its data. Never treat this APK as a production release.
