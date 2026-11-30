# Release signing

Release signing is the long-term identity of App-ToolsBox. The current release candidate uses a **new signing identity created on 2026-11-30**.

## Current identity

- Keystore (private; never commit): `signing/App-ToolsBox-release.jks` in the encrypted release kit.
- Alias: `app-toolsbox-release-2026`.
- Algorithm: RSA 4096; certificate signature: SHA256withRSA.
- Public certificate: `signing/App-ToolsBox-release-cert.pem`.
- Public key: `signing/App-ToolsBox-release-public-key.pem`.
- Full metadata and fingerprints: [RELEASE_SIGNING_INFO.md](./RELEASE_SIGNING_INFO.md).

## Private files — never commit

- `signing/App-ToolsBox-release.jks`
- `keystore.properties`
- `signing/KEY_INFO.txt`
- Base64 keystore data and all passwords.

`.gitignore` excludes JKS/keystore files and `keystore.properties`. The private keystore and credentials are supplied separately in an encrypted release kit.

## GitHub Actions signing

Open **Settings → Secrets and variables → Actions** in the repository and add these four Repository secrets from the encrypted release kit:

- `ANDROID_KEYSTORE_BASE64`
- `ANDROID_KEYSTORE_PASSWORD`
- `ANDROID_KEY_ALIAS`
- `ANDROID_KEY_PASSWORD`

The workflow reconstructs the JKS only on the temporary runner, writes a temporary `keystore.properties`, builds Release, and verifies the APK with `apksigner`. If all secrets are absent, CI can still build an unsigned Release candidate; a production release must use the signed artifact.

## Compatibility warning

This is a **new signing certificate**, not the previous app certificate. Android will reject it as an in-place update over an app installed with a different signing certificate. Existing installations must be uninstalled before installing this package; app-private data may be lost. Back up/export local data before migration.

## Key backup policy

Keep at least two encrypted offline copies of the JKS and credentials, stored separately from normal source control. Never share or commit the private keystore or passwords. Once this key is used for release, do not generate another key for routine updates.

## Generate a replacement key only for an intentional key rotation

`./signing/generate-release-key.sh` creates a different key. Do not run it for this release candidate; doing so would create a second identity.
