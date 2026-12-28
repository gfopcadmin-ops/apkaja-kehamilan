# Kalkulator Kehamilan & HPL — APK Aja

Menghitung **usia kehamilan** dari HPHT (hari pertama haid terakhir) sampai hari ini, dalam minggu + hari. — aplikasi Android offline buatan [APK Aja](https://apkaja.com/apk/kalkulator-kehamilan/). Tanpa iklan, tanpa pelacakan, tanpa izin apa pun.

## Fitur

- Menghitung **usia kehamilan** dari HPHT (hari pertama haid terakhir) sampai hari ini, dalam minggu + hari.
- Menghitung **perkiraan lahir (HPL)** dengan rumus Naegele: HPHT + 280 hari, disesuaikan panjang siklus haid (siklus − 28 hari).
- Menampilkan **trimester** (1: 0–13 minggu 6 hari, 2: 14–27 minggu 6 hari, 3: 28 minggu ke atas).
- Menampilkan **rentang lahir cukup bulan** 37–42 minggu dan sisa hari menuju HPL.
- Isian terakhir tersimpan otomatis di perangkat; **tanpa iklan, tanpa izin, tanpa internet**.

## Patokan perhitungan

| Bagian | Patokan |
|---|---|
| HPL | HPHT + 280 hari + (panjang siklus − 28) |
| Usia kehamilan | selisih hari HPHT → hari ini, dibagi 7 (minggu) + sisa hari |
| Trimester | T1 0–13 mgg 6 hr; T2 14–27 mgg 6 hr; T3 ≥28 mgg |
| Cukup bulan | 37–42 minggu (HPL − 21 hari s.d. HPL + 14 hari) |

Aplikasi ini alat bantu edukasi, **bukan pengganti** pemeriksaan dokter/bidan atau USG.

## Unduh

APK resmi hanya dirilis lewat **GitHub Releases** repositori ini:

- [Rilis terbaru](../../releases/latest) — `apkaja-kehamilan-1.0.0.apk` + `.sha256`
- Halaman informasi & tautan: https://apkaja.com/apk/kalkulator-kehamilan/

Verifikasi file setelah diunduh:

```bash
sha256sum apkaja-kehamilan-1.0.0.apk
```

Bandingkan dengan isi `apkaja-kehamilan-1.0.0.apk.sha256` di halaman rilis.

## Kompatibilitas

| | |
|---|---|
| Paket | `com.apkaja.kehamilan` |
| Versi | 1.0.0 (versionCode 1) |
| Android minimal | 7.0 (API 24) |
| Target SDK | 35 (Android 15) |
| Lisensi | MIT |
| Izin | tidak ada |
| Ukuran APK | ±50 KB |

## Privasi

Semua data (isian terakhir) disimpan lokal memakai `SharedPreferences`. Aplikasi tidak memiliki izin internet dan tidak mengirim data ke mana pun.

## Struktur proyek

```
AndroidManifest.xml          manifest (tanpa izin)
app.json                     metadata build (versionCode/versionName/minSdk/targetSdk)
res/values/strings.xml       nama aplikasi
res/mipmap-*/ic_launcher.png ikon peluncur
src/com/apkaja/kehamilan/MainActivity.java
```

Aplikasi ini ditulis dengan **Java 8 murni + Android framework** (tanpa AndroidX, tanpa Gradle) agar mudah diaudit dan APK-nya kecil. UI disusun programatik di `MainActivity.java`.

## Cara build

Prasyarat: JDK 17, Android SDK build-tools 35.0.0 + platform `android-35`. Skrip yang dipakai APK Aja ada di `tools/build_apk.py` (aapt2 → javac → d8 → zipalign → apksigner):

```bash
python build_apk.py path/ke/proyek-ini
# hasil: dist/kehamilan-1.0.0.apk + dist/kehamilan-1.0.0.apk.sha256
```

APK publik ditandatangani dengan kunci rilis APK Aja (bukan kunci debug). Jika kamu build sendiri, tanda tangan akan berbeda sehingga harus uninstall dulu sebelum memasang build lain.

## English

**Pregnancy Calculator & Due Date** — offline Android app that computes gestational age from LMP, estimated due date (Naegele + cycle adjustment), trimester and term window. No ads, no permissions, no internet. MIT.

## Lisensi

[MIT](LICENSE) © 2026 APK Aja (apkaja.com)
