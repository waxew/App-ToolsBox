# App-ToolsBox — Release Signing Identity

**Identity:** New signing identity generated on 2026-11-30. It is not the certificate used by any earlier installation.

| Field | Value |
|---|---|
| Application ID | `com.asteam.toolbox` |
| Release version | `2.1.1` |
| versionCode | `14` |
| Keystore format | JKS |
| Private key alias | `app-toolsbox-release` |
| Private key | RSA, 4096 bits |
| Certificate signature | SHA256withRSA |
| Subject | CN=App-ToolsBox Release, OU=Android Release, O=App-ToolsBox |
| Serial | `1FBB78ED84FD2176` |
| Valid from | 2026-11-30 17:13:25 UTC |
| Valid until | 2051-11-24 17:13:25 UTC |
| SHA-256 fingerprint | `5A:1B:00:7D:E8:3D:13:04:FF:03:3C:82:32:5F:22:34:9D:FB:45:29:69:44:7D:37:89:A6:1E:F0:EF:1E:17:09` |
| SHA-1 fingerprint | `F4:B7:05:CE:26:F1:51:04:F9:4A:5F:6E:0A:E1:F1:F0:75:FB:8F:6D` |

## Public material

- Certificate: [`App-ToolsBox-release-cert.pem`](./App-ToolsBox-release-cert.pem)
- Public key: [`App-ToolsBox-release-public-key.pem`](./App-ToolsBox-release-public-key.pem)

## Private material

The JKS contains the private key and is intentionally **not stored in this repository**. It is distributed separately in the encrypted release kit. Never commit the JKS, keystore passwords, or Base64 keystore data.

## GitHub Actions

Add the following repository secrets using the values in the encrypted release kit:

- `ANDROID_KEYSTORE_BASE64`
- `ANDROID_KEYSTORE_PASSWORD`
- `ANDROID_KEY_ALIAS`
- `ANDROID_KEY_PASSWORD`

The workflow decodes the JKS on the temporary runner, checks the exported certificate SHA-256 against the pinned fingerprint above, builds Release, and verifies the APK signature against the same identity.

## Critical compatibility notice

This is a new certificate. Android does not permit an in-place update over an existing installation signed by a different certificate. Users with an older differently-signed installation must uninstall it and install the new package. App-private data may be erased by uninstalling. Back up/export any required data before migrating users.

## Key backup policy

Keep at least two encrypted offline copies of the JKS and credentials, stored separately from normal source control. Never commit the JKS, keystore passwords, or Base64 keystore data. Once this identity is used for a public release, do not generate another key for routine updates.
