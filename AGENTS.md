# AGENTS.md — AI Coding Agent Instructions for PushFusion

## Repository Overview

**PushFusion** is a legacy push notification service and management system.
It was created in 2014 as a diploma project at HF-ICT by Benjamin Schudel, Jonathan Kunz,
and Jason Angelakos.

This repository is a **historical public snapshot / portfolio archive**.

---

## Legacy Status — Read This First

This project is **not actively developed**. It is published as a historical snapshot.

Before making any change, understand:
- The goal is **preservation**, not modernization.
- The codebase reflects the state of the art in **2014**.
- Technologies used (GCM, APNS binary protocol, MPNS, Spring 4, Hibernate 4, Java 8) are
  intentionally not updated.

---

## Technology Stack

| Layer | Technology |
|---|---|
| Backend language | Java 8 |
| Backend framework | Spring MVC 4, Spring Data JPA |
| Persistence | Hibernate 4, JPA 2, MySQL 5 |
| Build | Maven 3 (multi-module) |
| Push (Android) | Google Cloud Messaging (GCM) |
| Push (iOS) | Apple Push Notification Service (APNS) — legacy binary protocol |
| Push (Windows Phone) | Microsoft Push Notification Service (MPNS) |
| Frontend | AngularJS |
| Android test app | Eclipse ADT (Android project, API 16–19) |
| iOS test app | Xcode (Objective-C) |
| Windows Phone test app | Visual Studio (C#, Windows Phone 8) |

---

## Project Structure

```
workspace/pushfusion/          Maven multi-module backend
  pushfusion-core/             Domain, services, JPA repositories
  pushfusion-api/              REST API
  pushfusion-web/              Spring MVC web UI
  pushfusion-gcm/              GCM integration
  pushfusion-apns/             APNS integration
  pushfusion-mpns/             MPNS integration
pushfusion-frontend/           AngularJS UI
pushfusion-AndroidTestApp/     Android demo client (Eclipse/ADT)
pushfusion-iOSTestApp/         iOS demo client (Xcode/Objective-C)
pushfusion-WindowsPhoneTestApp/ Windows Phone demo client (VS/C#)
```

---

## Rules for AI Agents

### DO

- Respect the existing project structure and naming conventions.
- Keep changes small, focused, and clearly scoped.
- Preserve all original source code files, even if they contain legacy patterns.
- Add comments to explain changes if they touch legacy code.
- Follow the existing code style within each module (Java, Objective-C, C# conventions).
- When fixing bugs, stay as close as possible to the original code style.
- Treat `.gitignore`, `README.md`, `LICENSE`, `SECURITY.md`, and `AGENTS.md` as maintenance targets.

### DO NOT

- **Do not upgrade dependencies** unless explicitly requested with a specific task.
- **Do not migrate frameworks** (e.g. Spring 4 → Spring Boot, GCM → FCM, APNS binary → HTTP/2).
- **Do not perform large refactorings** unless explicitly requested.
- **Do not rename packages, modules, or classes** without explicit instruction.
- **Do not add new features** that were not part of the original project scope.
- **Do not commit generated files** (`.class`, `target/`, `bin/`, `gen/`, `DerivedData/`, etc.).
- **Do not commit IDE metadata** (`.settings/`, `.metadata/`, `.idea/`, `.vs/`, `xcuserdata/`, etc.).
- **Do not hardcode secrets** of any kind (passwords, API keys, tokens, certificates).
- **Do not commit push notification credentials** (APNS `.p12`, GCM API keys, MPNS certificates).
- **Do not commit keystores, signing keys, or `.p12`/`.jks`/`.pfx` files**.
- **Do not add a `dependabot.yml`** — this is a legacy archive, not an actively maintained project.
- **Do not speculate about what the project "should" do** — stay within documented scope.

---

## Security Rules for Agents

These rules apply to all automated and AI-assisted changes:

1. **Never output full secret values** — mask or redact any credentials found in code.
2. **Replace hardcoded credentials with placeholders** (e.g. `CHANGE_ME`) and document them in `SECURITY.md`.
3. **Never generate or suggest committing** `.p12`, `.jks`, `.keystore`, `.pfx`, `.pem`, `.key`, `.cer`, `.crt`, or `.mobileprovision` files.
4. **Flag all hardcoded URLs, passwords, tokens, and keys** as findings in your response.
5. **Do not add real push provider credentials** (GCM API key, APNS certificate, MPNS secrets) to any config file or source file.

---

## Known Sensitive Files (Handle With Care)

| File | Sensitivity | Note |
|---|---|---|
| `workspace/.../hibernate.properties` | High | DB credentials — password is a placeholder |
| `pushfusion-AndroidTestApp/.../CommonUtilities.java` | Medium | GCM Sender ID — legacy, not active |
| `pushfusion-AndroidTestApp/.../ServerUtilities.java` | Medium | Demo credentials — not active |
| `pushfusion-iOSTestApp/.../Constants.m` | Medium | Demo credentials, app UUID, server URL — not active |
| `workspace/.../EncryptionHelper.java` | Medium | Static SHA-1 salt — known weakness, do not worsen |

---

## Commit Guidelines

- Commit messages should be short and in the imperative form: `Fix`, `Update`, `Add`, `Remove`.
- Do not squash unrelated changes into one commit.
- The initial public release commit message is: `Initial public release`
- Subsequent changes should be atomic and descriptive.

---

## What This Repository Is Not

- Not a template for new projects.
- Not a reference implementation for modern push notifications.
- Not a security-hardened or production-ready system.

It is a **historical artifact** and a **portfolio piece** from a 2014 diploma project.
Treat it as such.
