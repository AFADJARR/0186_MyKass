# MyKass

Aplikasi Android Pengelolaan Kas Kelas: Iuran, Pembayaran, Pengeluaran, dan Saldo Kas

| Informasi | Keterangan |
|---|---|
| Mata kuliah | Pengembangan Aplikasi Mobile (Project Akhir 2026) |
| Pembuat | Achmad Fadjar Mufasirin (20240140186) |
| Platform | Android (Kotlin, Jetpack Compose), minSdk 26 (Android 8.0) |
| Repositori aplikasi | `0186_MyKass` (repositori ini) |
| Repositori API | `0186_API_MyKass` (Node.js + Express + MySQL), README API berisi daftar endpoint lengkap |
| Dokumen acuan | SRS MyKass (`docs/MyKass_SRS_0186.pdf`) |
| Status | Seluruh fitur utama dan pengujian akhir selesai |

## Daftar Isi

1. [Ringkasan](#1-ringkasan)
2. [Tujuan](#2-tujuan)
3. [Ruang Lingkup](#3-ruang-lingkup)
4. [Pengguna](#4-pengguna)
5. [Alur Singkat](#5-alur-singkat)
6. [Teknologi](#6-teknologi)
7. [Status Fitur terhadap Pedoman PAM 2026](#7-status-fitur-terhadap-pedoman-pam-2026)
8. [Status Fitur per Use Case](#8-status-fitur-per-use-case)
9. [Matriks CRUDS](#9-matriks-cruds)
10. [Entitas Basis Data](#10-entitas-basis-data)
11. [Struktur Proyek](#11-struktur-proyek)
12. [Cara Menjalankan](#12-cara-menjalankan)
13. [Progress Mingguan](#13-progress-mingguan)
14. [Rencana Pengerjaan](#14-rencana-pengerjaan)
15. [Pengujian](#15-pengujian)

## 1. Ringkasan

MyKass adalah aplikasi Android untuk mengelola kas kelas atau organisasi secara transparan. Aplikasi menghubungkan dua peran: Bendahara dan Anggota. Bendahara membuat iuran, memverifikasi pembayaran, mencatat pembayaran tunai, dan mencatat pengeluaran kas. Anggota melihat tagihan miliknya, mengunggah bukti pembayaran, dan memantau saldo kas kelas. Saldo kas dihitung dari total pembayaran berstatus lunas dikurangi total pengeluaran, sehingga setiap anggota dapat melihat kondisi kas kapan saja.

## 2. Tujuan

- Menggantikan pencatatan kas manual (buku catatan atau pesan grup) dengan pencatatan terpusat yang rapi dan mudah ditelusuri.
- Meningkatkan transparansi saldo dan pengeluaran bagi seluruh anggota.
- Menyimpan bukti pembayaran secara terpusat sehingga verifikasi oleh Bendahara lebih cepat.
- Memudahkan anggota mengetahui tagihan iuran yang belum dibayar.

## 3. Ruang Lingkup

**Termasuk**

- Register (selalu berperan Anggota), login, refresh token, dan logout
- Dua peran: Bendahara dan Anggota, dengan hak akses berbeda (role-based access)
- Pengelolaan anggota, iuran, pembayaran, kategori pengeluaran, dan pengeluaran kas (CRUDS)
- Unggah bukti pembayaran oleh Anggota (JPG atau PNG, maksimal 2 MB) dan verifikasi oleh Bendahara
- Pencatatan pembayaran tunai oleh Bendahara
- Beranda berisi saldo kas, total pemasukan, dan total pengeluaran sesuai peran
- Penyimpanan dan pembacaan file bukti pembayaran di penyimpanan lokal aplikasi

**Tidak termasuk**

- Pembayaran online atau payment gateway (pembayaran dilakukan di luar aplikasi, aplikasi hanya mencatat dan memverifikasi)
- Registrasi mandiri akun Bendahara (akun Bendahara dibuat lewat data awal di database)
- Notifikasi push, ringkasan tunggakan per anggota, dan ekspor laporan CSV
- Pengelolaan banyak kelas dalam satu server (satu server melayani satu kelas)
- Mode offline penuh dan penggunaan Room Database

## 4. Pengguna

| Peran | Cara akun dibuat | Kegunaan |
|---|---|---|
| Bendahara | Dibuat lewat skrip seed di repositori API, tanpa daftar | Kelola anggota, iuran, pembayaran, kategori, dan pengeluaran. Verifikasi bukti pembayaran dan catat pembayaran tunai |
| Anggota | Daftar lewat aplikasi, otomatis berperan Anggota | Lihat tagihan, bayar iuran dan unggah bukti, lihat pengeluaran, dan pantau saldo kas |

Login memakai satu halaman untuk kedua peran. Setelah masuk, aplikasi membaca peran dari data login lalu menampilkan menu sesuai peran.

## 5. Alur Singkat

**Alur Bendahara**

1. Bendahara login memakai akun awal dari database.
2. Bendahara menambahkan anggota (atau anggota mendaftar sendiri) dan membuat kategori pengeluaran.
3. Bendahara membuat iuran (nama, nominal, jatuh tempo). Sistem otomatis membuat tagihan berstatus belum untuk setiap anggota.
4. Ketika anggota mengunggah bukti, Bendahara menerima atau menolak bukti tersebut. Untuk pembayaran tunai, Bendahara mencatatnya langsung sebagai lunas.
5. Bendahara mencatat pengeluaran kas beserta kategorinya. Saldo kas diperbarui otomatis.

**Alur Anggota**

1. Anggota mendaftar lewat aplikasi, lalu login.
2. Anggota melihat tagihan iuran miliknya di menu Tagihan Saya.
3. Anggota membayar di luar aplikasi (transfer atau tunai). Untuk transfer, anggota mengunggah foto bukti sehingga status menjadi menunggu.
4. Setelah diverifikasi Bendahara, status menjadi lunas dan saldo kas bertambah.
5. Anggota memantau saldo kas dan daftar pengeluaran di Beranda dan menu Pengeluaran.

Alur status pembayaran: belum → menunggu → lunas. Jika bukti ditolak, status kembali ke belum.

## 6. Teknologi

| Bagian | Teknologi |
|---|---|
| UI | Jetpack Compose, Material 3 |
| Navigasi | Navigation Compose (satu Activity dengan NavHost) |
| State management | MVVM (ViewModel + Repository), dependency manual lewat ContainerApp dan PenyediaViewModel |
| REST client dan JSON | Retrofit + OkHttp + kotlinx.serialization (converter Retrofit) |
| Penyimpanan sesi | DataStore Preferences (access token, refresh token, data pengguna) |
| Refresh token | OkHttp Authenticator: saat server menjawab 401, aplikasi menukar refresh token lalu mengulang permintaan |
| Backend | Node.js + Express, repositori terpisah `0186_API_MyKass` |
| Database | MySQL (dijalankan lewat XAMPP) |
| Autentikasi | JWT (access token 15 menit dan refresh token 7 hari), kata sandi di-hash dengan bcrypt |
| File storage | Penyimpanan lokal aplikasi (`filesDir/bukti`). Gambar dikompres menjadi JPG di bawah 2 MB, disalin ke penyimpanan lokal, dan diunggah ke server agar dapat dibuka Bendahara |
| Tema dan resource | Palet navy, emas, dan krem lewat `colors.xml`. Seluruh teks layar lewat `strings.xml`, tanpa teks yang ditulis langsung di kode Compose |

## 7. Status Fitur terhadap Pedoman PAM 2026

Keterangan: ⏳ Belum dikerjakan · 🚧 Sedang dikerjakan · ✅ Selesai

| Ketentuan pedoman | Implementasi | Status |
|---|---|---|
| Login, register, JWT, refresh token | Layar Login dan Register berjalan dengan API. Refresh token otomatis dipasang di OkHttp dan sudah diuji dengan masa berlaku access token dipersingkat | ✅ |
| Otorisasi berbasis peran | Backend menolak akses yang bukan hak dengan 403 (sudah diuji). Menu Beranda dan tombol aksi pada setiap layar berbeda per peran | ✅ |
| Navigasi multi-halaman | Navigation Compose dengan satu NavHost: Login, Register, Beranda, Anggota, Iuran, Pembayaran, Kategori, dan Pengeluaran beserta layar detail dan ubah | ✅ |
| State management MVVM | ViewModel + Repository untuk seluruh fitur | ✅ |
| Minimal 4 entitas saling terhubung | 6 tabel: users, refresh_tokens, iuran, pembayaran, kategori_pengeluaran, pengeluaran | ✅ |
| Minimal 5 fitur CRUDS penuh | Anggota, Iuran, Pembayaran, Kategori Pengeluaran, dan Pengeluaran masing-masing memiliki Create, Read, Update, Delete, dan Search (pada Pembayaran: catat, unggah, verifikasi, hapus, dan cari) | ✅ |
| REST API dan parsing JSON | Aplikasi memanggil API sendiri lewat Retrofit dan mem-parsing JSON dengan kotlinx.serialization | ✅ |
| Database MySQL | MySQL tanpa Room, skema ada di repositori API | ✅ |
| File storage lokal | Bukti pembayaran dikompres, disimpan di penyimpanan lokal aplikasi, dan dibuka kembali dari sana | ✅ |
| UI hanya Jetpack Compose | Seluruh layar dibuat dengan Compose dan tema Material 3 | ✅ |
| README berisi status fitur dan progress mingguan | Dokumen ini | ✅ |

## 8. Status Fitur per Use Case

Keterangan: ⏳ Belum dikerjakan · 🚧 Sedang dikerjakan · ✅ Selesai

Use case mengikuti Use Case Diagram pada SRS (Lampiran A.2). Terdapat 11 use case unik dan 11 Activity Diagram (Lampiran A.3), satu diagram untuk setiap use case.

| Kode | Use Case | Aktor | Status |
|---|---|---|---|
| UC-01 | Autentikasi (Login dan Logout) | Bendahara, Anggota | ✅ |
| UC-02 | Register Akun Anggota | Anggota | ✅ |
| UC-03 | Lihat Beranda dan Saldo Kas | Bendahara, Anggota | ✅ |
| UC-04 | Lihat Tagihan | Anggota | ✅ |
| UC-05 | Bayar Iuran dan Unggah Bukti Pembayaran | Anggota | ✅ |
| UC-06 | Lihat Pengeluaran | Anggota | ✅ |
| UC-07 | Kelola Anggota | Bendahara | ✅ |
| UC-08 | Kelola Iuran | Bendahara | ✅ |
| UC-09 | Kelola Pembayaran (termasuk Catat Bayar Tunai dan Verifikasi Bukti Bayar) | Bendahara | ✅ |
| UC-10 | Kelola Pengeluaran | Bendahara | ✅ |
| UC-11 | Kelola Kategori Pengeluaran | Bendahara | ✅ |

## 9. Matriks CRUDS

Endpoint yang dipakai aplikasi (prefix `/api`). Dokumentasi lengkap, termasuk contoh dan aturan bisnis, ada di README repositori `0186_API_MyKass`.

| Fitur | Create | Read | Update | Delete | Search |
|---|---|---|---|---|---|
| Anggota | `POST /auth/register` (Bendahara menambah anggota lewat register) | `GET /users`, `GET /users/{id}` | `PUT /users/{id}` | `DELETE /users/{id}` | `?search=` (nama atau email) |
| Iuran | `POST /iuran` | `GET /iuran`, `GET /iuran/{id}` | `PUT /iuran/{id}` | `DELETE /iuran/{id}` | `?search=` |
| Pembayaran | `POST /pembayaran/{id}/tunai` (catat tunai) | `GET /pembayaran`, `GET /pembayaran/{id}` | `POST /pembayaran/{id}/bukti` (unggah bukti), `POST /pembayaran/{id}/verifikasi` | `DELETE /pembayaran/{id}` | `?search=`, `?status=` |
| Kategori Pengeluaran | `POST /kategori` | `GET /kategori` | `PUT /kategori/{id}` | `DELETE /kategori/{id}` | `?search=` |
| Pengeluaran | `POST /pengeluaran` | `GET /pengeluaran`, `GET /pengeluaran/{id}` | `PUT /pengeluaran/{id}` | `DELETE /pengeluaran/{id}` | `?search=` |

Endpoint tambahan: `POST /auth/register`, `POST /auth/login`, `POST /auth/refresh`, `POST /auth/logout`, dan `GET /ringkasan` (saldo kas).

Hak akses:

- Bendahara mengelola seluruh data (anggota, iuran, pembayaran, kategori, dan pengeluaran).
- Anggota hanya melihat dan mengunggah bukti untuk tagihan miliknya sendiri, serta melihat iuran, pengeluaran, dan saldo kas.
- Kategori yang masih dipakai data pengeluaran tidak dapat dihapus (respons 409).
- Anggota yang memiliki pembayaran lunas tidak dapat dihapus (respons 409). Akun Bendahara tidak dapat diubah atau dihapus lewat endpoint anggota.

## 10. Entitas Basis Data

| Tabel | Isi utama | Relasi |
|---|---|---|
| users | nama, email, kata sandi hash, peran (Bendahara atau Anggota) | 1 user punya banyak pembayaran dan refresh_tokens. User Bendahara membuat banyak iuran dan pengeluaran |
| refresh_tokens | token, masa berlaku, status cabut | Milik 1 user |
| iuran | nama, nominal, jatuh tempo | Dibuat 1 Bendahara, punya banyak pembayaran |
| pembayaran | status (belum, menunggu, lunas), tanggal bayar, path bukti | Milik 1 anggota dan 1 iuran |
| kategori_pengeluaran | nama kategori | 1 kategori punya banyak pengeluaran |
| pengeluaran | judul, jumlah, tanggal, catatan | Dicatat 1 Bendahara, termasuk 1 kategori |

Aturan saldo kas: **saldo = total nominal pembayaran berstatus lunas dikurangi total pengeluaran**. Perhitungan dilakukan di server (`GET /ringkasan`) agar konsisten.

## 11. Struktur Proyek

Struktur folder aplikasi (MVVM, mengikuti pola praktikum):

```
0186_MyKass/
├── app/src/main/java/com/example/mykass/
│   ├── apiservice/             # Interface Retrofit (ServiceApiMyKass)
│   ├── modeldata/              # Data class: User, Iuran, Pembayaran, Kategori, Pengeluaran, request/response
│   ├── penyimpanan/            # TokenStorage (DataStore) dan PenyimpananBukti (file bukti lokal)
│   ├── repositori/             # ContainerApp, repository per fitur, penanganan error API
│   ├── uiicontroller/
│   │   ├── route/              # Destinasi rute per layar
│   │   └── PetaNavigasi.kt     # NavHost, pengalihan saat sesi berakhir
│   ├── view/                   # Layar Compose per fitur
│   │   ├── auth/               # Login, Register (header navy)
│   │   ├── beranda/            # Beranda dan menu per peran
│   │   ├── anggota/
│   │   ├── iuran/
│   │   ├── pembayaran/
│   │   ├── kategori/
│   │   ├── pengeluaran/
│   │   └── komponen/           # Komponen Compose reusable (app bar, kotak cari, dialog hapus, format)
│   ├── viewmodel/              # ViewModel per fitur dan PenyediaViewModel
│   ├── ui/theme/               # Theme (palet navy emas), Type
│   ├── MyKassApplication.kt    # Pemegang ContainerApp
│   └── MainActivity.kt
├── app/src/main/res/values/    # strings.xml, colors.xml
├── docs/
│   ├── MyKass_SRS_0186.pdf
│   └── diagram/                # Use Case, Activity Diagram, ERD
└── README.md
```

Backend berada di repositori terpisah `0186_API_MyKass`.

## 12. Cara Menjalankan

Kebutuhan: Android Studio (dengan emulator), Node.js (LTS), XAMPP (MySQL), dan Git.

1. Siapkan dan jalankan API dari repositori `0186_API_MyKass`: nyalakan MySQL di XAMPP, impor `database/mykass.sql`, isi `.env`, jalankan `npm install`, `npm run seed`, lalu `npm run dev`. Pastikan `http://localhost:3000/api/ping` menjawab `{"status":"ok","database":"terhubung"}`.
2. Buka proyek aplikasi ini di Android Studio, tunggu Gradle sync selesai.
3. Jalankan di emulator (**Run**). Alamat API di aplikasi: `http://10.0.2.2:3000/api/`, yaitu alamat komputer dari sudut pandang emulator. Untuk perangkat fisik, ubah `baseUrl` di `ContainerApp.kt` menjadi alamat IP komputer di jaringan yang sama.

**Akun demo**

| Peran | Email | Kata sandi |
|---|---|---|
| Bendahara | `bendahara@mykass.com` | `bendahara123` |

Akun Anggota dibuat lewat tombol Daftar di aplikasi.

## 13. Progress Mingguan

Kewajiban pedoman: minimal satu progress per minggu, disertai commit. Tabel berikut hanya memuat minggu yang benar-benar ada pengerjaannya, sesuai riwayat pengerjaan.

**Minggu 1 (23 November 2026 – 29 November 2026)**

- Penentuan Tema dan Konsep Aplikasi (dikerjakan sebelum repositori dibuat, belum ada commit): Tema Keuangan, ide kas kelas, peran pengguna, dan fitur utama. Nama aplikasi ditetapkan menjadi MyKass.
- Penyusunan SRS (dikerjakan sebagai dokumen di luar repositori, dimasukkan ke repositori pada Minggu 2 dan 3): SRS Bab 1 sampai Bab 6 dan Lampiran A (Glossary, Use Case Diagram, Activity Diagram, ERD, dan Kamus Data), lalu revisi sesuai template.

**Minggu 2 (30 November 2026 – 6 Desember 2026)**

- Inisialisasi Proyek Android (90dfb0b): Pembuatan repositori dan proyek Android Studio (Kotlin, Jetpack Compose, minSdk 26).
- Resource Tema (d3e1b4d, f233fd6, dba23f1): Penambahan strings.xml, dimens.xml, dan warna tema Material 3.
- Dependensi (2d8de82, 3d31521): Penambahan Navigation Compose, ViewModel Compose, dan Material Icons lewat version catalog.
- Dokumentasi Perancangan (baad827, b972e3c): Penambahan README, SRS, dan diagram perancangan. Penyesuaian Use Case Diagram (11 use case) dengan Activity Diagram (11 diagram).

**Minggu 3 (7 Desember 2026 – 13 Desember 2026)**

- Struktur MVVM Praktikum (fc9beaf, ccd76b5): Penyesuaian struktur folder dan dependensi dengan pola praktikum (ContainerApp, PenyediaViewModel, version catalog).
- Backend (-): Skema MySQL dan seluruh endpoint REST API (autentikasi JWT dengan refresh token, anggota, iuran, pembayaran, kategori, pengeluaran, dan ringkasan) di repositori `0186_API_MyKass`, diuji lewat Postman.
- Model Data dan Layanan API (4e9552d, 3a488bc, 2c156e7): Data class, interface Retrofit `ServiceApiMyKass`, dan repository jaringan beserta penanganan pesan error dari server. Pada 8 Desember repository masih berupa dummy sementara, lalu diganti dengan repository jaringan yang terhubung ke API pada 9 Desember.
- Penyimpanan Sesi dan Refresh Token (7b19108, 7e4d2fd): `TokenStorage` berbasis DataStore, interceptor token, dan pembaruan token otomatis saat respons 401.
- Autentikasi dan Beranda (ad4e407, 0a01e6f): Layar Login dan Register, pengalihan otomatis saat sesi berakhir, kartu saldo kas, dan menu per peran.
- Kategori Pengeluaran dan Anggota (cf81b7a, 6d035f8): CRUDS lengkap, termasuk komponen reusable (app bar, kotak cari, dialog hapus) dan riwayat tagihan pada detail anggota.

**Minggu 4 (21 Desember 2026 – 27 Desember 2026)**

- Iuran (de3a497, a656537): CRUDS iuran dengan pemilih tanggal jatuh tempo. Tampilan Bendahara menampilkan status pembayaran per anggota, tampilan Anggota menampilkan tagihan miliknya.

**Minggu 5 (29 Desember 2026 – 30 Desember 2026)**

- Pengeluaran (55b2861, 5cfdc7a): CRUDS pengeluaran dengan pilihan kategori. Saldo di Beranda ikut berubah saat pengeluaran dicatat.
- Pembayaran dan File Storage (f158857, 0ba2898): Daftar tagihan dengan filter status, unggah bukti (kompres JPG di bawah 2 MB, simpan lokal, kirim ke server), verifikasi terima atau tolak, catat tunai, dan hapus tagihan.
- Penyempurnaan UI/UX (a0bba74, ce9c731, fb530c9): Palet navy, emas, dan krem, bar atas seragam, Login dan Register dengan header, Beranda dengan kartu saldo, kartu berbayang, dan label status berwarna.
- Resource String (8fbd273, ee01efd): Seluruh teks layar dipindahkan ke `strings.xml` dan seluruh warna ke `colors.xml`.
- Pengujian dan Validasi (-): Pengujian validasi input, aturan bisnis, hak akses per peran, ketahanan aplikasi, dan refresh token (rincian di bagian Pengujian), serta perbaikan bug yang ditemukan.
- Dokumentasi (-): README final dan perapian file yang tidak dipakai.

## 14. Rencana Pengerjaan

Target: minimal 30 commit, dikerjakan bertahap. Total commit pada repositori aplikasi ini: 205. Repository dummy dipakai sementara pada 8 Desember, lalu diganti repository jaringan yang terhubung ke API (repositori `0186_API_MyKass`) pada 9 Desember.

Keterangan: ⏳ Belum dikerjakan · 🚧 Sedang dikerjakan · ✅ Selesai

| No | Kelompok pekerjaan | Perkiraan commit | Target minggu | Status |
|---|---|---|---|---|
| 1 | Setup proyek Android (minSdk 26, dependensi via version catalog) | 2 | 2 | ✅ |
| 2 | Resource tema: strings, dimens, warna Material 3 | 2 | 2 | ✅ |
| 3 | Model data, ApiService, dan repository jaringan | 3 | 3 | ✅ |
| 4 | DataStore token, ContainerApp, interceptor, dan refresh token otomatis | 3 | 3 | ✅ |
| 5 | Login dan Register (ViewModel, layar, validasi) | 3 | 3 | ✅ |
| 6 | Navigation Compose dan pengalihan sesi | 2 | 3 | ✅ |
| 7 | Komponen reusable (app bar, kotak cari, dialog konfirmasi, format) | 2 | 3 | ✅ |
| 8 | Beranda dan ringkasan saldo kas | 2 | 3 | ✅ |
| 9 | CRUDS Kategori Pengeluaran | 3 | 3 | ✅ |
| 10 | CRUDS Anggota | 3 | 3 | ✅ |
| 11 | CRUDS Iuran | 3 | 4 | ✅ |
| 12 | CRUDS Pengeluaran | 3 | 5 | ✅ |
| 13 | Pembayaran: tagihan, unggah bukti, dan file storage lokal | 3 | 5 | ✅ |
| 14 | Verifikasi bukti dan catat pembayaran tunai (Bendahara) | 2 | 5 | ✅ |
| 15 | Validasi input, penanganan error, dan penyempurnaan UI/UX (tema, strings.xml) | 2 | 5 | ✅ |
| 16 | Pengujian dan perbaikan bug | 2 | 5 | ✅ |
| 17 | README final: status fitur dan cara menjalankan | 1 | 5 | ✅ |

Jadwal minggu (hanya minggu yang ada pengerjaannya):

| Minggu | Tanggal |
|---|---|
| 1 | 23 – 29 November 2026 |
| 2 | 30 November – 6 Desember 2026 |
| 3 | 7 – 13 Desember 2026 |
| 4 | 21 – 27 Desember 2026 |
| 5 | 29 – 30 Desember 2026 |

## 15. Pengujian

Pengujian dilakukan manual pada emulator Android (Pixel) yang terhubung ke API lokal, ditambah pengecekan endpoint lewat Postman.

| Kelompok | Skenario yang diuji | Hasil |
|---|---|---|
| Validasi input | Login dengan kolom kosong dan sandi salah. Register dengan sandi kurang dari 6 karakter, konfirmasi berbeda, dan email yang sudah terdaftar. Form iuran, pengeluaran, kategori, dan anggota dengan kolom kosong, nilai 0, dan angka sangat besar | Ditolak dengan pesan yang jelas, aplikasi tidak berhenti |
| Aturan bisnis | Kategori yang dipakai pengeluaran, anggota dengan pembayaran lunas, dan iuran dengan pembayaran lunas tidak dapat dihapus (respons 409). Tagihan lunas tidak dapat dihapus | Sesuai aturan |
| Alur pembayaran | Unggah bukti, terima, tolak (status kembali ke belum dan bukti dihapus), catat tunai, dan tagihan otomatis untuk anggota baru. Foto besar dikompres sebelum diunggah | Sesuai alur |
| Hak akses | Anggota tidak melihat tombol tambah, ubah, dan hapus pada fitur milik Bendahara. Endpoint milik Bendahara dipanggil dengan token Anggota (403) dan tanpa token (401) | Sesuai aturan |
| Ketahanan | Server dimatikan (pesan gagal terhubung dan tombol coba lagi), layar diputar saat mengisi form, tombol simpan ditekan dua kali, pencarian dengan karakter khusus, dan keluar lalu buka kembali aplikasi | Aplikasi tetap stabil |
| Refresh token | Masa berlaku access token dipersingkat menjadi 15 detik, lalu menu dibuka setelah token kedaluwarsa | Token diperbarui otomatis tanpa login ulang |
