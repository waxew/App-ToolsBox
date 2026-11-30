#!/usr/bin/env bash
set -euo pipefail
umask 077

KEYSTORE="signing/App-ToolsBox-release.jks"
ALIAS="app-toolsbox-release"

if [[ -e "$KEYSTORE" ]]; then
  echo "Refusing to overwrite existing $KEYSTORE" >&2
  exit 1
fi

mkdir -p signing
read -rsp "Store password: " STORE_PASSWORD
echo
read -rsp "Key password: " KEY_PASSWORD
echo

keytool -genkeypair \
  -v \
  -keystore "$KEYSTORE" \
  -storetype JKS \
  -storepass "$STORE_PASSWORD" \
  -keypass "$KEY_PASSWORD" \
  -alias "$ALIAS" \
  -keyalg RSA \
  -keysize 4096 \
  -sigalg SHA256withRSA \
  -validity 9125 \
  -dname "CN=App-ToolsBox Release, OU=Android Release, O=App-ToolsBox"

echo "Created a NEW signing identity at $KEYSTORE."
echo "Export the public certificate and store two encrypted offline backups."
echo "Do not use this replacement script for routine version updates."
