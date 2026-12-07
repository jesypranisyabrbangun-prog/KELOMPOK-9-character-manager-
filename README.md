# 🎮 CHARACTER MANAGER SPRINT #7
### JavaFX Desktop Application — Tim MVC

<p align="center">
  <strong>Kelompok 9 | Java Visual (SIH-6406)</strong>
  <br>
  Universitas Prima Indonesia
</p>

---

## 📌 Tentang Proyek

**Character Manager** adalah aplikasi desktop berbasis JavaFX yang dikembangkan untuk mengelola data karakter menggunakan arsitektur **Model–View–Controller (MVC)**.

Aplikasi ini merupakan pengembangan dari versi sebelumnya yang menggunakan Java Swing menjadi aplikasi JavaFX dengan antarmuka yang lebih modern dan terstruktur.

## 👥 Identitas Kelompok

| Keterangan | Identitas |
|---|---|
| Kelompok | 9 |
| Anggota 1 | Jesy Pranisya Br Bangun |
| NIM | 253303621230 |
| Anggota 2 | Den Gegana |
| NIM | 253303621242 |
| Program Studi | Sistem Informasi |
| Universitas | Universitas Prima Indonesia |
| Mata Kuliah | Java Visual (SIH-6406) |

## 🛠️ Teknologi yang Digunakan

| Teknologi | Keterangan |
|---|---|
| Java 17 | Bahasa pemrograman |
| JavaFX 21 | Framework antarmuka desktop |
| Maven | Build dan dependency management |
| FXML | Desain antarmuka |
| Scene Builder | Perancangan tampilan |
| Visual Studio Code | Editor kode |
| Git & GitHub | Version control dan kolaborasi |

## ✨ Fitur Aplikasi

- ➕ Menambahkan karakter baru.
- 🎭 Memilih tipe karakter.
- 📊 Mengatur level karakter.
- 🔢 Menampilkan total karakter.
- 📈 Menghitung rata-rata level karakter.
- ⚠️ Memvalidasi nama kosong.
- 🔍 Mencegah nama karakter duplikat.
- 🔄 Mereset formulir input.

## 🏗️ Arsitektur MVC

Proyek menggunakan pola arsitektur **Model–View–Controller (MVC)** untuk memisahkan tanggung jawab setiap bagian aplikasi.

| Komponen | Tanggung Jawab |
|---|---|
| Model | Mengelola data karakter, tipe karakter, dan validasi |
| View | Menampilkan antarmuka menggunakan JavaFX dan FXML |
| Controller | Menghubungkan View dengan Model serta menangani interaksi pengguna |

### Struktur Folder Utama

```text
KELOMPOK-9-character-manager/
│
├── CharacterManagerController/
│   ├── src/
│   │   └── main/
│   │       ├── java/
│   │       │   └── com/unpri/charactermanager/
│   │       │       ├── controller/
│   │       │       ├── model/
│   │       │       └── CharacterManagerApp.java
│   │       │
│   │       └── resources/
│   │           └── com/unpri/charactermanager/
│   │               └── view/
│   │                   └── CharacterView.fxml
│   │
│   ├── docs/
│   │   └── Screenshots
│   │
│   └── pom.xml
│
└── README.md
```

## 🚀 Cara Menjalankan Aplikasi

### Persyaratan

- JDK 17
- Maven 3.10.2
- JavaFX 21

### Langkah Menjalankan

1. Clone repository:

```bash
git clone https://github.com/jesypranisyabrbangun-prog/KELOMPOK-9-character-manager-.git
```

2. Masuk ke folder aplikasi:

```bash
cd KELOMPOK-9-character-manager-/CharacterManagerController
```

3. Jalankan aplikasi:

```bash
mvn clean javafx:run
```

## 📸 Screenshots Aplikasi dan Pengujian

### 1. Tampilan Utama

![Tampilan Utama](./CharacterManagerController/docs/tampilan%20utama.png)

### 2. Pengujian Jumlah Karakter

![Pengujian Jumlah Karakter](./CharacterManagerController/docs/periksa%20jumlah%20-%20Copy.png)

### 3. Pengujian Rata-rata Level

![Pengujian Rata-rata Level](./CharacterManagerController/docs/RATA%20RATA%20LEVEL.png)

### 4. Pengujian Tombol Reset

![Pengujian Tombol Reset](./CharacterManagerController/docs/tombol%20riset.png)

### 5. Pengujian Validasi Nama

![Pengujian Validasi Nama](./CharacterManagerController/docs/validasi%20nama.png)

## 🔗 Repository

**GitHub:**  
https://github.com/jesypranisyabrbangun-prog/KELOMPOK-9-character-manager-

---

<p align="center">
  <strong>Character Manager Sprint #7 — Kelompok 9</strong>
  <br>
  Universitas Prima Indonesia
</p>


