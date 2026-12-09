# Clint Browser sebagai library DL Akun Manager

Folder ini adalah source Clint Browser **v1.2.7-r2**
(https://github.com/jhaiian/ClintBrowser, lisensi GPLv3, oleh @jhaiian)
yang **diubah menjadi Android library** (`com.android.library`) supaya
bisa dipakai DL Akun Manager sebagai AAR — tanpa instal terpisah.

Yang diubah dari source asli (semua dicatat di `CATATAN-PERUBAHAN-ID.md`
bagian v0.6.7-ID-clintlib):

- `app/build.gradle.kts`: application → library; applicationId, version,
  splits, signing, dan flavors dihapus; `IS_FOSS=false` dipertahankan.
- `app/src/main/AndroidManifest.xml`: Application class, ikon, label, dan
  tema aplikasi dihapus (milik DL); MAIN/LAUNCHER, Custom Tab Launcher,
  alias downloader, boot receiver, dan Custom Tabs Service dihapus supaya
  DL tidak jadi penangkap tautan/sistem; otoritas FileProvider diubah
  menjadi `com.jhaiian.clint.fileprovider` (tetap) supaya tidak bentrok
  dengan provider DL.
- 9 titik pemakaian FileProvider memakai otoritas tetap di atas.
- Baru: `app/src/main/java/com/jhaiian/clint/app/ClintLibrary.kt` —
  pengganti `ClintApplication.onCreate`, dipanggil DL sebelum membuka
  activity Clint.

Cara build (di GitHub Actions, job Android di `.github/workflows/release.yml`):
`./gradlew :app:assembleRelease` di folder ini → AAR di
`app/build/outputs/aar/app-release.aar` → disalin ke
`src-tauri/plugins/account-session/android/libs/clint-browser.aar` →
dipakai plugin DL sebagai `implementation(files("libs/clint-browser.aar"))`.

Toolchain build AAR tetap milik Clint sendiri (Gradle 9.9.1 + AGP 9.5.1 +
Kotlin 2.4.21 + JDK 17), terpisah dari toolchain Tauri — jadi tidak
bentrok. Sesi akun dan login DL tetap memakai WebView DL sendiri.
