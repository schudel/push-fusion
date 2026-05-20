# Security Policy

## Project Status

PushFusion is a **historical public snapshot** of a diploma project created in 2014.
It is **not actively maintained** and is **not intended for production use** without a comprehensive
security review and modernization effort.

---

## No Active Security Maintenance

This project does not receive security patches, dependency updates, or active vulnerability remediation.
Known issues (listed below) are retained as-is to preserve the historical state of the codebase.

---

## Not For Production Use

Do **not** deploy this application in a production environment without:

1. A full security audit
2. Replacing all deprecated cryptographic primitives (SHA-1 password hashing)
3. Migrating to current versions of all dependencies (Spring, Hibernate, etc.)
4. Replacing all deprecated push notification APIs (GCM → FCM, legacy APNS binary protocol → HTTP/2)
5. Removing all hardcoded or placeholder credentials
6. Establishing proper secret management (e.g. environment variables, Vault, cloud secret stores)

---

## Known Security Issues

These issues were identified during the public-release preparation.
Items marked **Mitigated** have been addressed; items marked **Accepted Legacy Risk** are
retained as historical code and documented here for transparency.

| Severity | Location | Status | Description |
|---|---|---|---|
| **High** | `pushfusion-core/src/main/resources/hibernate.properties` | Mitigated | Database password replaced with placeholder `CHANGE_ME`. Real credentials must be set locally and must **never** be committed. |
| **High** | `pushfusion-AndroidTestApp/…/ServerUtilities.java` | Mitigated | Hardcoded demo credentials replaced with `CHANGE_ME` placeholders. |
| **High** | `pushfusion-iOSTestApp/…/Constants.m` | Mitigated | Hardcoded demo credentials, app UUID replaced with `CHANGE_ME` placeholders. |
| **High** | `pushfusion-WindowsPhoneTestApp/…/MainPage.xaml.cs` | Mitigated | Hardcoded demo credentials replaced with `CHANGE_ME` placeholders. |
| **High** | `pushfusion-core/…/UserServiceImpl.java` | Mitigated | Hardcoded default admin password in `initializeAdministrator()` seed method replaced with `CHANGE_ME` placeholder. |
| **High** | `pushfusion-core/…/NotificationTest.java` | Mitigated | Real GCM API key, GCM device registration ID, APNS certificate password, and APNS device token replaced with `CHANGE_ME` placeholders. These were test values used during the 2014 diploma project and are no longer active credentials. |
| **High** | `workspace/.../pushfusion-apns/src/main/resources/iOSTestAppCert.p12` | Mitigated | Real APNS certificate excluded from repository via `.gitignore` (`*.p12`). Not staged, not committed. |
| **Medium** | `pushfusion-AndroidTestApp/…/CommonUtilities.java` | Accepted Legacy Risk | GCM Sender ID hardcoded. GCM is deprecated and this project ID is no longer active. |
| **Medium** | `pushfusion-iOSTestApp/…/Constants.m` | Accepted Legacy Risk | Server URL `http://www.pushfusion.com/pushfusion-web` hardcoded. Domain is not operated by the authors and may be expired or reassigned. |
| **Medium** | `pushfusion-core/…/EncryptionHelper.java` | Accepted Legacy Risk | Static salt used for SHA-1 password hashing. SHA-1 is insecure for password storage. Do not worsen; do not deploy without replacing. |

### Test Fixtures

| File | Description |
|---|---|
| `workspace/.../pushfusion-apns/src/test/resources/clientStore.p12` | Self-signed test keystore. Password: `123456`. Not a real APNS credential. Tracked intentionally as a unit-test fixture. |
| `workspace/.../pushfusion-apns/src/test/resources/serverStore.p12` | Self-signed test keystore. Password: `123456`. Not a real APNS credential. Tracked intentionally as a unit-test fixture. |

---

## Push Notification Credentials

Push notification credentials are **not included** in this repository and are excluded via `.gitignore`:

- **APNS (Apple):** `.p12` certificates and provisioning profiles
- **GCM/FCM (Google):** API keys / `google-services.json`
- **MPNS (Microsoft):** Certificate files

**Never commit push notification credentials, keystores, or signing certificates to this repository.**

---

## Reporting Security Issues

This project is a legacy archive and does not have an active security response team.

If you identify a security issue in this historical codebase that you believe warrants attention:

1. **Do not post secrets, credentials, or sensitive data in public GitHub Issues.**
2. Use [GitHub Private Vulnerability Reporting](https://docs.github.com/en/code-security/security-advisories/guidance-on-reporting-and-writing/privately-reporting-a-security-vulnerability)
   to report the issue privately if needed.
3. For general observations, open a public Issue — but omit any actual credential values.

Response time is not guaranteed as this project is not actively maintained.
