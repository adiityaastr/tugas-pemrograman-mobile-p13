# Aplikasi Data Buku Perpustakaan (SQLite)

Aplikasi Android sederhana untuk mengelola data buku perpustakaan secara offline menggunakan database SQLite. Aplikasi ini merupakan implementasi dari materi **Pemrograman Mobile - SQLite pada Android**.

## Fitur

Aplikasi ini memiliki fitur CRUD lengkap:

1. **Simpan Data** - Menambahkan data buku baru ke database SQLite.
2. **Tampilkan Data** - Menampilkan seluruh data buku yang tersimpan.
3. **Update Data** - Mengubah data buku berdasarkan kode buku.
4. **Hapus Data** - Menghapus data buku berdasarkan kode buku.

## Struktur Tabel

| Field         | Tipe Data | Keterangan       |
|---------------|-----------|------------------|
| `kode_buku`   | TEXT      | Primary Key      |
| `judul_buku`  | TEXT      | Judul buku       |
| `penulis`     | TEXT      | Nama penulis     |

## Komponen Utama

- **`DatabaseHelper.java`** - Class helper yang mengelola pembuatan dan upgrade database SQLite.
- **`MainActivity.java`** - Activity utama yang menangani logika CRUD dan interaksi dengan pengguna.
- **`activity_main.xml`** - Layout antarmuka aplikasi dengan input field, tombol CRUD, dan TextView hasil.

## Cara Penggunaan

1. Masukkan **Kode Buku**, **Judul Buku**, dan **Penulis**.
2. Tekan tombol **Simpan** untuk menyimpan data.
3. Tekan tombol **Tampilkan Data** untuk melihat semua data buku.
4. Masukkan **Kode Buku** yang sudah ada, isi data baru, lalu tekan **Update**.
5. Masukkan **Kode Buku** yang ingin dihapus, lalu tekan **Hapus**.

## Teknologi

- **Bahasa**: Java
- **IDE**: Android Studio
- **Database**: SQLite
- **Minimum SDK**: Sesuai konfigurasi `build.gradle.kts`

## Alur Kerja

```
User Input
    ↓
MainActivity
    ↓
DatabaseHelper
    ↓
SQLite Database
    ↓
Tabel buku_perpustakaan
```

## Catatan

- Aplikasi ini menggunakan `rawQuery()` dan `execSQL()` untuk operasi database sesuai contoh pada materi pembelajaran.
- Data tersimpan secara lokal di perangkat dan dapat diakses tanpa koneksi internet.
