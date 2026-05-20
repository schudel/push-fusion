# GitHub Copilot Instructions — PushFusion

## Project Context

**PushFusion** is a legacy push notification service and management system.
Created in 2014 as a diploma project (*Diplomarbeit*) at HF-ICT.

**Authors:** Benjamin Schudel (primary developer), Jonathan Kunz, Jason Angelakos.

This repository is a **historical public snapshot** — it is not actively developed
or modernized. The code reflects 2014 technology choices intentionally.

---

## What This Project Does

PushFusion is a server-side push notification management system that:
- Manages apps and registered devices across multiple platforms
- Sends push notifications via GCM (Android), APNS (iOS), and MPNS (Windows Phone)
- Provides a web-based management UI (Spring MVC + AngularJS frontend)
- Exposes a REST API for device registration

Test apps for Android, iOS, and Windows Phone demonstrate push notification delivery.

---

## Technology Stack

- **Backend:** Java 8, Spring MVC 4, Spring Data JPA, Hibernate 4, MySQL 5, Maven 3
- **Push (Android):** Google Cloud Messaging (GCM) — deprecated, 2014
- **Push (iOS):** Apple Push Notification Service (APNS) — legacy binary protocol
- **Push (Windows Phone):** Microsoft Push Notification Service (MPNS)
- **Frontend:** AngularJS
- **Android test app:** Eclipse ADT / Android project (Objective-C)
- **iOS test app:** Xcode / Objective-C
- **Windows Phone test app:** Visual Studio / C#

---

## Copilot Behavior Rules

### Respect Legacy Context

- Do **not** suggest migrating to Spring Boot, FCM, modern APNS HTTP/2, or any newer framework.
- Do **not** suggest upgrading Maven dependencies unless explicitly requested.
- Do **not** suggest large refactors, package renames, or architectural changes.
- Do **not** add features that were not part of the original project.
- Suggest only minimal, targeted changes directly relevant to the task at hand.

### Security Rules (Strict)

- **Never suggest hardcoding** passwords, API keys, tokens, certificates, or any credentials.
- **Never generate or suggest committing** `.p12`, `.jks`, `.keystore`, `.pfx`, `.pem`, `.cer`, `.crt`, or `.mobileprovision` files.
- **Never output real credential values** found in source — always mask or replace with `CHANGE_ME`.
- **Always recommend** environment variables or local config files (excluded from git) for secrets.
- **Flag immediately** any code that would expose credentials in logs, HTTP responses, or stack traces.
- **Do not add a `dependabot.yml`** — this is a legacy archive.

### Push Notification Credentials

- GCM API keys belong in the database (AndroidAppConfiguration), not in source files.
- APNS certificates (`.p12`) must never be committed — they are gitignored.
- MPNS certificates, if any, must never be committed.
- Remind the developer to configure these locally and outside the repository.

### Project-Specific Conventions

- Java package root: `com.pushfusion`
- Maven artifact group: `com.pushfusion`
- Spring MVC controllers follow the pattern in `pushfusion-web`
- JPA repositories follow Spring Data conventions in `pushfusion-core`
- Android project uses Eclipse ADT layout (not Gradle)
- iOS code is Objective-C, not Swift
- Windows Phone code is C#

### Contributors

When mentioning contributors or generating copyright headers, use:
- **Primary developer / Copyright holder:** Benjamin Schudel
- **Project members:** Jonathan Kunz, Jason Angelakos
- **Year:** 2014

---

## Files to Treat With Care

| File | Reason |
|---|---|
| `workspace/.../hibernate.properties` | Contains DB config — password placeholder must not be replaced with a real value |
| `pushfusion-AndroidTestApp/.../CommonUtilities.java` | Contains GCM Sender ID — legacy, not active |
| `pushfusion-iOSTestApp/.../Constants.m` | Contains demo credentials and server URL — not active |
| `workspace/.../EncryptionHelper.java` | SHA-1 + static salt — known legacy weakness |
| `.gitignore` | Comprehensive multi-platform ignore — changes should be additive and conservative |

---

## What NOT to Generate

- `dependabot.yml`
- Dockerfile or CI/CD pipelines (unless explicitly requested)
- New build scripts or Makefiles
- Any file containing real credentials, certificates, or push provider tokens
- Modernized versions of the legacy code unless explicitly requested
