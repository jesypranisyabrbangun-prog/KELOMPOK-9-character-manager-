# 🎮 CHARACTER MANAGER SPRINT #7
### JavaFX Desktop Application — Tim MVC

<p align="center">
  <strong>Kelompok 9 | Java Visual (SIH-6406)</strong><br>
  Universitas Prima Indonesia
</p>

---

## 1. Deskripsi Proyek

**Character Manager** adalah aplikasi desktop berbasis JavaFX yang digunakan untuk mengelola data karakter. Aplikasi ini dikembangkan dengan menerapkan pola arsitektur **Model-View-Controller (MVC)** sebagai pengembangan dari aplikasi Swing pada Sprint sebelumnya.

Aplikasi memungkinkan pengguna menambahkan karakter, melihat jumlah karakter, menghitung rata-rata level, dan melakukan validasi data.

## 2. Identitas Kelompok

| Keterangan | Informasi |
|---|---|
| Kelompok | 9 |
| Mata Kuliah | Java Visual (SIH-6406) |
| Program Studi | Sistem Informasi |
| Universitas | Universitas Prima Indonesia |

### Anggota Kelompok

| No. | Nama | NIM |
|---|---|---|
| 1 | Jesy Pranisya Br Bangun | 253303621230 |
| 2 | Den Gegana | 253303621242 |

## 3. Teknologi yang Digunakan

- Java Development Kit (JDK) 17
- JavaFX 21
- Apache Maven
- FXML
- Scene Builder
- Visual Studio Code
- Git dan GitHub

## 4. Fitur Aplikasi

1. Menambahkan karakter baru.
2. Memilih tipe karakter.
3. Mengatur level karakter (1–99).
4. Memvalidasi nama karakter.
5. Mencegah nama karakter duplikat.
6. Menampilkan jumlah seluruh karakter.
7. Menghitung rata-rata level karakter.
8. Mereset formulir input.

## 5. Arsitektur MVC

Aplikasi menggunakan pola **Model-View-Controller (MVC)**.

| Komponen | Tanggung Jawab |
|---|---|
| Model | Mengelola data karakter dan aturan validasi |
| View | Menampilkan antarmuka menggunakan JavaFX dan FXML |
| Controller | Menghubungkan tampilan dengan Model dan menangani interaksi pengguna |

### Struktur Kode Utama

```text
CharacterManagerFX/
├── pom.xml
├── CONTRACT.md
├── docs/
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
        │       ├── controller/
        │       │   └── CharacterController.java
        │       └── model/
        │           ├── Character.java
        │           ├── CharacterManager.java
        │           └── CharacterType.java
        └── resources/
            └── com/unpri/charactermanager/
                └── view/
                    └── CharacterView.fxml
```

## 6. Tampilan dan Dokumentasi Aplikasi

### Tampilan Utama
![Tampilan Utama](CharacterManagerFX/docs/tampilan%20utama.png)

### Validasi Nama Karakter
![Validasi Nama](CharacterManagerFX/docs/validasi%20nama.png)

### Pemeriksaan Jumlah Karakter
![Pemeriksaan Jumlah](CharacterManagerFX/docs/periksa%20jumlah%20-%20Copy.png)

### Rata-Rata Level
![Rata-Rata Level](CharacterManagerFX/docs/RATA%20RATA%20LEVEL.png)

### Tombol Reset
![Tombol Reset](CharacterManagerFX/docs/tombol%20riset.png)

## 7. Cara Menjalankan Aplikasi

Pastikan JDK 17 dan Maven sudah terpasang.

Buka terminal pada folder proyek `CharacterManagerFX`, kemudian jalankan:

```bash
mvn clean javafx:run
```

## 8. Repository GitHub

Source code proyek dapat dilihat melalui tautan berikut:

[GitHub - Kelompok 9 Character Manager](https://github.com/jesypranisyabrbangun-prog/KELOMPOK-9-character-manager-)

---

**Character Manager Sprint #7 — Kelompok 9**  
Universitas Prima Indonesia
