# DL Akun Manager

**Semua akun AI kamu, dalam satu aplikasi.** Pindah akun secepat ketuk jari, tiap akun tetap terisolasi, dan semua AI bisa ngobrol bareng dalam satu grup chat.

Dibangun dengan Tauri 2 untuk Android, iOS, macOS, dan Windows. Antarmuka berbahasa Indonesia.

## Kenapa DL Akun Manager?

- **Pindah akun instan** — ketuk chip akun di Bilah Pindah Cepat (atau `Ctrl/⌘ + 1–9`).
- **Satu akun, satu ruang** — data tiap akun terisolasi penuh, tidak tercampur.
- **Grup multi-AI** — gabungkan Muse, ChatGPT, dan lainnya dalam satu grup; mode Paralel, Tinjauan, dan Relai; sebut `@anggota` bila perlu.
- **Browser Clint bawaan** — tab Browser memakai Clint Browser yang sudah jadi bagian aplikasi (dengan pemblokir iklan), tanpa instal terpisah.
- **Sinkronisasi terenkripsi** — transfer LAN via QR (AES-256-GCM), WebDAV / Gist / Cloudflare Worker, cadangan `.dlam`.
- **Proxy pool** — proxy per akun, `vmess / vless / ss / trojan / hysteria2 / tuic`, rotasi otomatis saat gagal.
- **Buku Catatan Global** — catatan Markdown yang bisa dibaca dan ditulis AI, tersinkron antar perangkat.

## Layanan yang didukung

Muse (Meta) · Hark · Cue · Xiaodou (Doubao) · ChatGPT (Dot) · API / CLI / situs kustom (OpenAI-kompatibel, ChatGPT, Claude, Gemini).

## Coba di Android (tanpa Android Studio)

1. Fork/clone repo ini, buka tab **Actions** → workflow **Build installers** → **Run workflow** → pilih `android_variant: debug`.
2. Tunggu hijau (±10–30 menit untuk build pertama), unduh artifact **`android-arm64-debug`**, install APK-nya.
3. Tambah akun lewat tombol **+**, login seperti biasa, dan mulai pindah akun.

Untuk versi release (bertanda tangan): simpan 4 secret keystore di repo (`ANDROID_KEYSTORE_BASE64`, `ANDROID_KEYSTORE_PASSWORD`, `ANDROID_KEY_ALIAS`, `ANDROID_KEY_PASSWORD`), lalu jalankan workflow yang sama dengan `android_variant: release`.

> **Pindah dari APK lama?** Identifier aplikasi ini `com.dl.akunmanager` — APK baru tidak bisa menimpa APK lama. Export dulu cadangan `.dlam` (**Saya → Sinkronisasi terenkripsi → Cadangan terenkripsi**), uninstall APK lama, install yang baru, lalu impor cadangannya.

Dikembangkan oleh **mamatreborn**.

## Lisensi

Lihat `LICENSE`. Clint Browser di `clint-browser/` berlisensi GPLv3 (© jhaiian).
