# Character Manager Sprint #7 — Tim MVC

Aplikasi **Character Manager** merupakan proyek tugas kelompok mata kuliah Java Visual (SIH-6406), Program Studi Sistem Informasi, Universitas Prima Indonesia.

Proyek ini merupakan pengembangan dari Character Manager versi Swing (v0.6) menjadi aplikasi desktop berbasis JavaFX (v0.7) dengan menerapkan pola arsitektur **Model–View–Controller (MVC)**.

## Identitas Kelompok

| Keterangan | Informasi |
|---|---|
| Kelompok | 9 |
| Ketua Kelompok | Jesy Pranisya Br Bangun |
| NIM | 253303621230 |
| Anggota | Den Gegana |
| NIM | 253303621242 |
| Mata Kuliah | Java Visual (SIH-6406) |
| Program Studi | Sistem Informasi |
| Universitas | Universitas Prima Indonesia |

## Teknologi yang Digunakan

- Java 17
- JavaFX 21
- Maven
- FXML
- Scene Builder
- Visual Studio Code
- Git dan GitHub

## Struktur Proyek

```text
CharacterManagerFX/
├── README.md
├── CONTRACT.md
├── pom.xml
├── docs/
│   ├── MODEL-SKELETON.md
│   ├── MODEL-VALIDATION.md
│   ├── MODEL-TEST.md
│   ├── VIEW-SKELETON.md
│   ├── CONTROLLER-SKELETON.md
│   ├── MVC-SKELETON.md
│   ├── MANAGER-FEATURES.md
│   ├── tampilan utama.png
│   ├── periksa jumlah - Copy.png
│   ├── RATA RATA LEVEL.png
│   ├── tombol riset.png
│   └── validasi nama.png
└── src/
    └── main/
        ├── java/
        │   └── com/unpri/charactermanager/
        │       ├── CharacterManagerApp.java
        │       ├── model/
        │       │   ├── Character.java
        │       │   ├── CharacterType.java
        │       │   └── CharacterManager.java
        │       └── controller/
        │           └── CharacterController.java
        └── resources/
            └── com/unpri/charactermanager/
                └── view/
                    └── CharacterView.fxml
```

## Fitur Aplikasi

- Menambahkan karakter baru.
- Memilih tipe karakter.
- Menentukan level karakter.
- Melakukan validasi nama dan level.
- Mencegah nama karakter yang sama.
- Menampilkan daftar karakter.
- Menampilkan jumlah karakter.
- Menampilkan rata-rata level karakter.
- Mereset formulir input.

## Cara Menjalankan Aplikasi

Pastikan Java 17 dan Maven sudah terpasang.

Buka terminal pada folder `CharacterManagerFX`, kemudian jalankan:

```bash
mvn clean javafx:run
```

## Arsitektur MVC

| Bagian | Tanggung Jawab |
|---|---|
| Model | Mengelola data karakter, tipe karakter, dan validasi |
| View | Menampilkan antarmuka aplikasi menggunakan JavaFX dan FXML |
| Controller | Menghubungkan interaksi pengguna dengan Model dan View |

## Dokumentasi Pengerjaan

Dokumentasi lengkap setiap bagian pengerjaan kelompok tersedia melalui Google Docs:

1. [Dokumentasi Model](https://docs.google.com/document/d/1N7rkQWrFmwtkK8gWbp2Pp-gYZdf6c-bRA5p-fR2PNyU/edit?usp=sharing)
2. [Dokumentasi View](https://docs.google.com/document/d/1xTNVox_WdB-96RXFTjcLDZhWW2QMfeyA10iy1dPRDLg/edit?usp=sharing)
3. [Dokumentasi Controller](https://docs.google.com/document/d/162Zq7YQOradwYDQGrkxziSq7WDutkLjUmp79We3APrQ/edit?usp=sharing)

## Screenshots Aplikasi dan Pengujian

### 1. Tampilan Utama Character Manager

![Tampilan Utama](docs/tampilan%20utama.png)

### 2. Pengujian Jumlah Karakter

![Periksa Jumlah](docs/periksa%20jumlah%20-%20Copy.png)

### 3. Pengujian Average Level

![Rata-rata Level](docs/RATA%20RATA%20LEVEL.png)

### 4. Pengujian Tombol Reset

![Tombol Reset](docs/tombol%20riset.png)

### 5. Pengujian Validasi Nama

![Validasi Nama](docs/validasi%20nama.png)

## Aturan Kolaborasi Git

- Pengembangan dilakukan melalui branch sesuai tanggung jawab.
- Perubahan diajukan melalui Pull Request.
- Perubahan diperiksa sebelum digabungkan ke branch `main`.
- Dokumentasi utama README.md dan CONTRACT.md disimpan dalam proyek.

## Repository

GitHub: [KELOMPOK-9-character-manager-](https://github.com/jesypranisyabrbangun-prog/KELOMPOK-9-character-manager-)

---

**Kelompok 9 — Character Manager Sprint #7**

Universitas Prima Indonesia