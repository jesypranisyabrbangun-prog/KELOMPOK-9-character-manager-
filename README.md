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
KELOMPOK-9-character-manager-
│
├── README.md
├── CONTRACT.md
├── .gitignore
│
└── CharacterManagerFX/
    ├── pom.xml
    ├── docs/
    │   ├── MODEL-SKELETON.md
    │   ├── MODEL-VALIDATION.md
    │   ├── MODEL-TEST.md
    │   ├── VIEW-SKELETON.md
    │   ├── CONTROLLER-SKELETON.md
    │   ├── MVC-SKELETON.md
    │   └── MANAGER-FEATURES.md
    │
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
            │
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

Buka terminal pada folder utama repositori, kemudian jalankan:

```powershell
cd CharacterManagerFX
mvn javafx:run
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

## Aturan Kolaborasi Git

- Pengembangan dilakukan melalui branch sesuai tanggung jawab.
- Perubahan diajukan melalui Pull Request.
- Perubahan diperiksa sebelum digabungkan ke branch `main`.
- Dokumentasi utama README.md dan CONTRACT.md disimpan di root repositori.

## Repository

GitHub: https://github.com/jesypranisyabrbangun-prog/KELOMPOK-9-character-manager-

---

**Kelompok 9 — Character Manager Sprint #7**  
Universitas Prima Indonesia