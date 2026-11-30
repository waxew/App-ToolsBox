# App-ToolsBox — Release Signing Identity

**Identity:** New signing identity generated on 2026-11-30. It is not the certificate used by any earlier installation.

| Field | Value |
|---|---|
| Application ID | `com.asteam.toolbox` |
| Release version | `2.1.1` |
| versionCode | `14` |
| Keystore format | JKS |
| Private key alias | `app-toolsbox-release-2026` |
| Private key | RSA, 4096 bits |
| Certificate signature | SHA256withRSA |
| Subject | CN=App-ToolsBox Release, OU=Android, O=App-ToolsBox |
| Serial | `46FD3467B17344E5` |
| Valid from | 2026-11-30 17:02:10 UTC |
| Valid until | 2051-11-24 17:02:10 UTC |
| SHA-256 fingerprint | `5E:40:03:80:A2:16:5E:CE:8A:8E:4D:7B:A3:AE:22:07:53:EA:A3:DB:DD:F5:44:E2:D8:0D:1E:60:A4:68:58:6A` |
| SHA-1 fingerprint | `30:A8:5B:A2:55:B2:53:BB:1A:1D:67:CD:3E:FB:8A:89:25:68:0D:2F` |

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

The workflow decodes the keystore on the temporary runner, builds Release, and runs `apksigner verify` when a signed APK is produced.

## Critical compatibility notice

This certificate is new. Android does not permit an in-place update over an existing installation signed by a different certificate. Users with an older differently-signed installation must uninstall it and install the new package. App-private data may be erased by uninstalling. Back up/export any required data before migrating users.

Once this identity is used for a public release, preserve at least two encrypted offline backups of the JKS and passwords. Losing this key prevents future updates signed with this identity.
