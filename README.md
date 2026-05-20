# PushFusion

> **Historical Public Snapshot** — This repository is published as a portfolio archive.
> It is not actively maintained and is not recommended for production use without a full security review.

<p align="center">
  <img src="docs/screenshots/pushfusion.png" alt="PushFusion logo" width="160">
</p>

PushFusion is a legacy push notification service and management system with test clients for Android, iOS, and Windows Phone. It was created in 2014 as a diploma project (*Diplomarbeit*) at [HF-ICT](https://www.hf-ict.ch/) by Benjamin Schudel, Jonathan Kunz, and Jason Angelakos.

---

## Background

PushFusion was built as a practical learning project around:

- **Backend development** with Java, Spring MVC, Hibernate, and Maven
- **Mobile push notifications** across multiple platforms (GCM, APNS, MPNS)
- **Cross-platform integration** with test clients on three different mobile ecosystems

It was Benjamin Schudel's first larger Java-based application and served as a hands-on introduction to enterprise Java development, REST APIs, and mobile back-end services.

The Android, iOS, and Windows Phone apps were created solely to test and demonstrate push notification delivery — they are not production apps.

---

## Architecture Overview

```
┌─────────────────────────────────────────────────────┐
│                  PushFusion Backend                 │
│                                                     │
│  pushfusion-web   ◄──────────────────────────────  │  Spring MVC Web UI
│  pushfusion-api   ◄──────────────────────────────  │  REST API
│  pushfusion-core  ─── domain, services, JPA repos  │
│  pushfusion-gcm   ─── Google GCM integration       │
│  pushfusion-apns  ─── Apple APNS integration       │
│  pushfusion-mpns  ─── Microsoft MPNS integration   │
└───────────┬─────────────────────────────────────────┘
            │ sends push notifications
   ┌────────┼────────────────────┐
   ▼        ▼                   ▼
Android   iOS              Windows Phone
Test App  Test App         Test App
(GCM)     (APNS)           (MPNS)
```

---

## Project Structure

```
push-fusion/
├── workspace/
│   └── pushfusion/                  # Maven multi-module backend (Java)
│       ├── pom.xml                  # Parent POM
│       ├── pushfusion-core/         # Domain model, services, JPA repositories
│       ├── pushfusion-api/          # REST API layer (Spring MVC)
│       ├── pushfusion-web/          # Web UI (Spring MVC + JSP/Thymeleaf)
│       ├── pushfusion-gcm/          # Google Cloud Messaging integration
│       ├── pushfusion-apns/         # Apple Push Notification Service integration
│       └── pushfusion-mpns/         # Microsoft Push Notification Service integration
├── pushfusion-frontend/             # AngularJS management UI
├── pushfusion-AndroidTestApp/       # Android demo/test client (ADT/Eclipse project)
├── pushfusion-iOSTestApp/           # iOS demo/test client (Xcode project)
└── pushfusion-WindowsPhoneTestApp/  # Windows Phone demo/test client (Visual Studio)
```

---

## Components

### Backend — `workspace/pushfusion/`

Multi-module Maven project built with **Java 8**, **Spring MVC 4**, **Spring Data JPA**, **Hibernate 4**, and **MySQL 5**.

| Module | Description |
|---|---|
| `pushfusion-core` | Domain entities (App, Device, User, Notification), services, JPA repositories |
| `pushfusion-api` | REST API endpoints for device registration and dashboard |
| `pushfusion-web` | Spring MVC web application with login, dashboard, app management, user management |
| `pushfusion-gcm` | Google Cloud Messaging (GCM) sender — sends push notifications to Android devices |
| `pushfusion-apns` | Apple Push Notification Service (APNS) integration — sends push notifications to iOS devices |
| `pushfusion-mpns` | Microsoft Push Notification Service (MPNS) — sends push notifications to Windows Phone devices |

### Frontend — `pushfusion-frontend/`

AngularJS-based management UI. Intended to complement the Spring MVC web application.

### Android Test App — `pushfusion-AndroidTestApp/`

Eclipse/ADT Android project targeting API level 19. Registers the device with PushFusion via GCM and displays received push notifications.

- GCM Sender ID must be configured in `CommonUtilities.java`
- Server URL must point to a running PushFusion backend

### iOS Test App — `pushfusion-iOSTestApp/`

Xcode project for iOS. Registers the device via APNS and forwards the device token to PushFusion.

- Server URL and app credentials are configured in `Constants.m`
- Requires a valid Apple Push Notification certificate (`.p12`) — **not included**

### Windows Phone Test App — `pushfusion-WindowsPhoneTestApp/`

Visual Studio / C# project. Demonstrates toast notifications via MPNS.

---

## Prerequisites

> These reflect the original 2014 development environment. Modern toolchains may require adaptation.

**Backend:**
- Java 8
- Maven 3.x
- MySQL 5.x (database: `pushfusion`)
- A running Servlet container (e.g. Apache Tomcat 7/8)

**Android Test App:**
- Eclipse ADT or Android Studio (import as legacy Android project)
- Android SDK API Level 16+

**iOS Test App:**
- Xcode 5/6 (original target)
- Apple Developer account with Push Notification entitlement
- Valid APNS `.p12` certificate (provisioning profile — **not included in this repository**)

**Windows Phone Test App:**
- Visual Studio 2012/2013
- Windows Phone 8 SDK

---

## Setup / Import

### Backend (Maven)

```bash
cd workspace/pushfusion
mvn install
```

Configure your database connection in:

```
workspace/pushfusion/pushfusion-core/src/main/resources/hibernate.properties
```

Set `hibernate.connection.password` to your actual MySQL password (do not commit it).

Deploy `pushfusion-web` as a WAR to your Servlet container.

### Android Test App

Import `pushfusion-AndroidTestApp/workspace/` as an Eclipse ADT workspace or import the project into Android Studio as a legacy project.

Update `CommonUtilities.java`:
- `SERVER_URL` — URL of your running PushFusion backend
- `SENDER_ID` — your Google Cloud Messaging project number

### iOS Test App

Open `pushfusion-iOSTestApp/pushfusion-iOSTestApp.xcodeproj` in Xcode.

Update `Constants.m`:
- `pushNotificationURL` / `geoLocationURL` — URL of your running PushFusion backend
- `appId` — your PushFusion app UUID
- `username` / `password` — credentials for your PushFusion instance

Provide your own APNS `.p12` certificate and configure it in `pushfusion-apns`.

### Windows Phone Test App

Open `pushfusion-WindowsPhoneTestApp/Toast Notification Sample/C#/sdkToastNotificationCS.sln` in Visual Studio.

---

## Configuration

The backend is configured via property files under `workspace/pushfusion/pushfusion-core/src/main/resources/`:

| File | Purpose |
|---|---|
| `hibernate.properties` | Database connection (driver, URL, username, **password — do not commit real values**) |
| `log4j.properties` | Logging configuration |

Spring Security is configured in `pushfusion-web/src/main/resources/security.xml`.

---

## Security Notes

- **Do not commit** real database credentials, push notification certificates, keystores, or API keys.
- The `hibernate.properties` file contains a `CHANGE_ME` placeholder for the database password. Set the real password locally only.
- APNS certificates (`.p12` files) are excluded by `.gitignore`. Provide your own certificate locally.
- See [SECURITY.md](SECURITY.md) for the full security notice.

---

## Known Limitations

- GCM (Google Cloud Messaging) has been replaced by FCM (Firebase Cloud Messaging) and is no longer available. The Android integration does not work with current Google APIs.
- APNS legacy binary protocol (used here) has been deprecated by Apple in favor of the HTTP/2 API.
- MPNS (Microsoft Push Notification Service) was discontinued by Microsoft.
- The project targets Java 8 and Spring 4, which are both end-of-life. Do not use in production without a comprehensive update and security audit.
- SHA-1 is used for password hashing in `EncryptionHelper.java`. This is considered insecure by current standards.
- This project was a learning exercise and does not claim to be a production-grade system.

---

## Screenshots

These screenshots show the original PushFusion management UI from the 2014 diploma project. They are preserved as part of this historical public snapshot.

<p>
  <img src="docs/screenshots/dashboard.png" alt="Dashboard" width="48%">
  <img src="docs/screenshots/devicesgeo.png" alt="Device geo view" width="48%">
</p>

<p>
  <img src="docs/screenshots/managepushs.png" alt="Manage push notifications" width="48%">
  <img src="docs/screenshots/sendpush.png" alt="Send push notification" width="48%">
</p>

<p>
  <img src="docs/screenshots/statistics.png" alt="Statistics" width="48%">
  <img src="docs/screenshots/statistics2.png" alt="Statistics detail" width="48%">
</p>

---

## Credits

PushFusion was created as a diploma project at [HF-ICT](https://www.hf-ict.ch/) in 2014.

| Name | Role |
|---|---|
| **Benjamin Schudel** | Primary developer |
| **Jonathan Kunz** | Project member |
| **Jason Angelakos** | Project member |

The GCM and APNS integration modules are based on open-source reference implementations available at the time (2012–2014).

---

## License

MIT License — see [LICENSE](LICENSE) for details.

Copyright (c) 2014–2026 Benjamin Schudel
