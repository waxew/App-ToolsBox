# Release signing

کلید Release هویت دائمی نسخه‌های منتشرشده برنامه است. اگر کلید Production افشا شود، امنیت زنجیره انتشار به خطر می‌افتد؛ اگر گم شود، انتشار به‌روزرسانی با همان هویت مشکل‌ساز می‌شود.

## فایل‌های خصوصی

این فایل‌ها نباید Commit شوند:

- `signing/App-ToolsBox-release.jks`
- `keystore.properties`
- `signing/KEY_INFO.txt`

`.gitignore` این موارد را مسدود می‌کند.

## تولید کلید جدید

```bash
./signing/generate-release-key.sh
```

فقط قبل از اولین انتشار عمومی درباره کلید نهایی تصمیم بگیرید. پس از انتشار، همان کلید/هویت امضا برای نسخه‌های بعدی حفظ شود.

## Fingerprint

```bash
keytool -list -v -keystore signing/App-ToolsBox-release.jks -alias app-toolsbox
```

از کلید و رمزها حداقل دو نسخه پشتیبان رمزگذاری‌شده و جدا از سیستم توسعه نگهداری کنید.


## GitHub Actions signing (recommended)

برای تولید Release امضاشده در CI، چهار مقدار زیر را در مسیر
**Repository → Settings → Secrets and variables → Actions → New repository secret**
ثبت کنید:

- `ANDROID_KEYSTORE_BASE64`: محتوای Base64 فایل keystore موجود.
- `ANDROID_KEYSTORE_PASSWORD`: رمز keystore.
- `ANDROID_KEY_ALIAS`: نام alias کلید Production.
- `ANDROID_KEY_PASSWORD`: رمز کلید.

تبدیل keystore به Base64:

Linux:
```bash
base64 -w 0 signing/App-ToolsBox-release.jks
```

PowerShell:
```powershell
[Convert]::ToBase64String([IO.File]::ReadAllBytes("signing/App-ToolsBox-release.jks"))
```

مقادیر را فقط در GitHub Actions Secrets وارد کنید؛ آن‌ها را در چت، سورس، فایل‌های مستندات یا Commit قرار ندهید. Workflow در صورت وجود هر چهار Secret، keystore را موقتاً روی runner می‌سازد و امضای APK را با `apksigner` اعتبارسنجی می‌کند. اگر Secretها تنظیم نشده باشند، Release unsigned باقی می‌ماند و CI این موضوع را به‌صورت Warning اعلام می‌کند.

**مهم:** از همان keystore و alias نسخه Production قبلی استفاده کنید. ساخت کلید جدید جایگزین کلید قبلی نمی‌شود و امکان آپدیت مستقیم نسخه نصب‌شده را از بین می‌برد.
