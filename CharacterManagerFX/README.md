# Character Manager FX v0.7 — Kelompok 9

Migrasi Character Manager dari Swing (v0.6) ke JavaFX + FXML (v0.7).

Mata Kuliah Java Visual (SIH-6406) · Universitas Prima Indonesia  
Program Studi Sistem Informasi.

## 1. Anggota dan Peran

| Nama | NIM | Peran | Username GitHub | Branch |
|---|---|---|---|---|
| Jesy Pranisya Br Bangun | 253303621230 | Ketua Kelompok dan Model Manager | jesypranisyabrbangun-prog | feature/model |
| Den Gegana | 253303621242 | View Manager dan Controller Manager | [username GitHub Den Gegana] | feature/view dan feature/controller |

## 2. Teknologi

- Java 17
- JavaFX 21
- Maven
- Scene Builder
- Visual Studio Code
- Git dan GitHub

## 3. Cara Menjalankan

```bash
git clone https://github.com/jesypranisyabrbangun-prog/KELOMPOK-9-character-manager-.git
cd KELOMPOK-9-character-manager-/CharacterManagerFX
mvn javafx:run
```

## 4. Struktur Project

```text
CharacterManagerFX/
├── pom.xml
├── README.md
├── CONTRACT.md
└── src/
    ├── main/
    │   ├── java/
    │   │   └── com/unpri/charactermanager/
    │   │       ├── CharacterManagerApp.java
    │   │       ├── model/
    │   │       │   ├── Character.java
    │   │       │   ├── CharacterType.java
    │   │       │   └── CharacterManager.java
    │   │       └── view/
    │   │           └── CharacterController.java
    │   └── resources/
    │       └── com/unpri/charactermanager/view/
    │           └── CharacterView.fxml
```

## 5. Alur MVC (Tombol Simpan)

1. View menerima input pengguna melalui tombol Simpan.
2. Controller menjalankan `handleSave()`.
3. Controller meneruskan data karakter ke Model.
4. Model melakukan validasi dan menyimpan karakter.
5. Controller menjalankan `refreshList()`.
6. View menampilkan kartu karakter dan memperbarui bar status.

## 6. Screenshot Aplikasi

Screenshot akan ditambahkan setelah aplikasi JavaFX selesai dibuat dan diuji.

- Aplikasi kosong: `docs/01-kosong.png`
- Aplikasi berisi data: `docs/02-data.png`
- Pesan error validasi: `docs/03-error.png`
- Tampilan Scene Builder: `docs/04-scene-builder.png`

## 7. Bukti Model Bersih

Perintah pemeriksaan:

```bash
grep -rn "javafx\|javax.swing" src/main/java/com/unpri/charactermanager/model
```

Hasil pemeriksaan akan dicantumkan setelah implementasi Model selesai.

## 8. Tabel Pengujian

| No. | Input | Hasil Diharapkan | Hasil Nyata | Lapisan yang Menangkap |
|---|---|---|---|---|
| 1 | Nama kosong | Pesan nama wajib diisi | Belum diuji | Controller / Model |
| 2 | Level 0 | Pesan level tidak valid | Belum diuji | Model |
| 3 | Level 100 | Pesan level tidak valid | Belum diuji | Model |
| 4 | Type null | Karakter ditolak | Belum diuji | Model |
| 5 | Nama duplikat | Karakter tidak ditambahkan | Belum diuji | Model |
| 6 | Nama valid | Karakter berhasil ditambahkan | Belum diuji | Model |
| 7 | Level 1 | Karakter berhasil ditambahkan | Belum diuji | Model |
| 8 | Level 99 | Karakter berhasil ditambahkan | Belum diuji | Model |
| 9 | Tombol Reset | Input dikosongkan | Belum diuji | Controller |
| 10 | Daftar karakter kosong | Jumlah 0 dan rata-rata 0 | Belum diuji | Model / View |

## 9. Kolaborasi Git

- Repository: [KELOMPOK-9-character-manager-](https://github.com/jesypranisyabrbangun-prog/KELOMPOK-9-character-manager-)
- Branch utama: `main`
- Branch Model: `feature/model`
- Branch View: `feature/view`
- Branch Controller: `feature/controller`
- Merge strategy: Akan ditentukan bersama anggota kelompok.

Pull Request yang sudah merged:
- [PR Model — akan ditambahkan]
- [PR View — akan ditambahkan]
- [PR Controller — akan ditambahkan]

## 10. Pembagian Kerja

Kelompok 9 terdiri dari dua orang anggota. Pembagian tugas dilakukan dengan sistem rangkap peran agar seluruh bagian pengembangan aplikasi dapat diselesaikan.

| No. | Nama Anggota | NIM | Peran | Tanggung Jawab |
|---|---|---|---|---|
| 1 | Jesy Pranisya Br Bangun | 253303621230 | Ketua Kelompok dan Model Manager | Mengelola repository, mengatur koordinasi, mengembangkan Model, menguji aturan bisnis, dan membantu integrasi proyek. |
| 2 | Den Gegana | 253303621242 | View Manager dan Controller Manager | Mengembangkan tampilan FXML, mengatur Scene Builder, membuat Controller, dan menghubungkan View dengan Model. |

## 11. Analisis Individu (Google Docs — Bagian E)

- Jesy Pranisya Br Bangun — [Link