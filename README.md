# Character Manager v0.7 — Kelompok 9

## Deskripsi Proyek

Character Manager v0.7 merupakan pengembangan dari aplikasi Character Manager v0.6 yang sebelumnya menggunakan Java Swing. Pada versi 0.7, aplikasi dikembangkan menggunakan JavaFX dan FXML dengan menerapkan pola arsitektur Model-View-Controller (MVC).

Pengembangan ini bertujuan untuk memisahkan bagian Model, View, dan Controller agar setiap bagian memiliki tanggung jawab yang jelas. Dengan pola MVC, pengelolaan data karakter, tampilan aplikasi, dan proses interaksi dapat diatur secara terstruktur.

## Identitas Proyek

- **Nama Proyek:** Character Manager v0.7
- **Kode Kelompok:** Kelompok 9
- **Mata Kuliah:** Java Visual (SIH-6406)
- **Program Studi:** Sistem Informasi
- **Universitas:** Universitas Prima Indonesia (UNPRI)
- **Repository:** [KELOMPOK-9-character-manager-](https://github.com/jesypranisyabrbangun-prog/KELOMPOK-9-character-manager-)

## Anggota dan Peran

| Nama | NIM | Peran | Username GitHub | Branch |
|---|---|---|---|---|
| Jesy Pranisya Br Bangun | 253303621230 | Pengerjaan Model, View, integrasi, dan dokumentasi | jesypranisyabrbangun-prog | feature/model, feature/view |

**Keterangan:** Pengerjaan proyek ini dilakukan oleh satu orang, yaitu Jesy Pranisya Br Bangun.

## Teknologi

- Java JDK 17
- JavaFX 21
- FXML
- Maven
- Scene Builder
- Visual Studio Code
- Git dan GitHub

## Fitur Aplikasi

- Menambahkan karakter baru.
- Memilih tipe karakter.
- Mengatur level karakter dari 1 sampai 99.
- Memvalidasi nama karakter.
- Mencegah penambahan nama karakter yang sama.
- Menampilkan jumlah karakter.
- Menghitung rata-rata level karakter.
- Menampilkan daftar karakter yang berhasil ditambahkan.
- Mereset formulir input.

## Cara Menjalankan Aplikasi

Pastikan Java JDK 17 dan Maven sudah terpasang.

Clone repository:

```bash
git clone https://github.com/jesypranisyabrbangun-prog/KELOMPOK-9-character-manager-.git
```

Masuk ke folder repository dan proyek JavaFX:

```bash
cd KELOMPOK-9-character-manager-
cd CharacterManagerFX
```

Jalankan aplikasi:

```bash
mvn javafx:run
```

## Struktur Project

Struktur utama proyek:

```text
KELOMPOK-9-character-manager-/
│
├── CharacterManagerFX/
│   ├── pom.xml
│   ├── docs/
│   │   ├── tampilan utama.png
│   │   ├── validasi nama.png
│   │   ├── periksa jumlah - Copy.png
│   │   ├── RATA RATA LEVEL.png
│   │   └── tombol riset.png
│   │
│   └── src/
│       └── main/
│           ├── java/
│           │   └── com/unpri/charactermanager/
│           │       ├── CharacterManagerApp.java
│           │       ├── model/
│           │       │   ├── Character.java
│           │       │   ├── CharacterType.java
│           │       │   └── CharacterManager.java
│           │       └── controller/
│           │           └── CharacterController.java
│           │
│           └── resources/
│               └── com/unpri/charactermanager/
│                   └── view/
│                       └── CharacterView.fxml
│
├── README.md
└── CONTRACT.md
```

## Alur MVC (Tombol Simpan)

Alur kerja aplikasi ketika pengguna menekan tombol Simpan:

1. **View:** Pengguna memasukkan nama karakter, memilih tipe, dan menentukan level.
2. **Controller:** `CharacterController.handleSave()` menerima input dari View.
3. **Model:** Controller memproses data karakter melalui `CharacterManager`.
4. **Model:** `addCharacter()` digunakan untuk menambahkan karakter ke dalam daftar.
5. **Controller:** Memperbarui tampilan setelah proses penyimpanan berhasil.
6. **View:** Daftar karakter, jumlah karakter, dan rata-rata level ditampilkan.

## Implementasi View / FXML

Bagian View dibuat menggunakan JavaFX dan FXML dengan bantuan Scene Builder. FXML digunakan untuk menyusun komponen antarmuka, sedangkan `fx:controller` menghubungkan tampilan dengan kelas Controller.

Komponen antarmuka yang digunakan meliputi:

- **TextField:** menerima input nama karakter.
- **ComboBox:** menyediakan pilihan tipe karakter.
- **Spinner:** mengatur level karakter.
- **Button:** menjalankan aksi Simpan dan Reset.
- **Label:** menampilkan pesan, status, jumlah karakter, dan informasi lainnya.
- **Container:** menampilkan daftar karakter.

File FXML disimpan pada:

`CharacterManagerFX/src/main/resources/com/unpri/charactermanager/view/CharacterView.fxml`

## Kontrak Komponen FXML

| fx:id | Fungsi |
|---|---|
| `nameField` | Input nama karakter |
| `typeCombo` | Memilih tipe karakter |
| `levelSpinner` | Mengatur level karakter |
| `messageLabel` | Menampilkan pesan |
| `cardsBox` | Menampilkan daftar karakter |
| `countLabel` | Menampilkan jumlah karakter |
| `statusLabel` | Menampilkan status aplikasi |


## full reqest yang sudah di-marge

1. PR Model Manager
   [PR #1 - Implement character model and manager](https://github.com/jesypranisyabrbangun-prog/KELOMPOK-9-character-manager-/pull/1)
   [PR #2 - add model skeleton documentation](https://github.com/jesypranisyabrbangun-prog/KELOMPOK-9-character-manager-/pull/5)

2. PR View Manager
   [PR #1 - add JavaFX character view](https://github.com/jesypranisyabrbangun-prog/KELOMPOK-9-character-manager-/pull/2)
   [PR #2 - add view skeleton documentation](https://github.com/jesypranisyabrbangun-prog/KELOMPOK-9-character-manager-/pull/6)

3. PR Controller manager
   [PR #1 - integrate JavaFX controllerFeature/controller](https://github.com/jesypranisyabrbangun-prog/KELOMPOK-9-character-manager-/pull/3)
   [PR #2 - add controller skeleton documentation](https://github.com/jesypranisyabrbangun-prog/KELOMPOK-9-character-manager-/pull/7)

4. PR 

## Screenshot Aplikasi

Screenshot berikut merupakan dokumentasi tampilan aplikasi.

### 1. Tampilan Utama

![Tampilan Utama](CharacterManagerFX/docs/tampilan%20utama.png)

### 2. Validasi Nama

![Validasi Nama](CharacterManagerFX/docs/validasi%20nama.png)

### 3. Pemeriksaan Jumlah Karakter

![Pemeriksaan Jumlah](CharacterManagerFX/docs/periksa%20jumlah%20-%20Copy.png)

### 4. Rata-rata Level

![Rata-rata Level](CharacterManagerFX/docs/RATA%20RATA%20LEVEL.png)

### 5. Tombol Reset

![Tombol Reset](CharacterManagerFX/docs/tombol%20riset.png)

## Bukti Model Bersih

Model dibuat agar tidak bergantung pada JavaFX maupun Java Swing. Pemisahan ini menjaga agar Model hanya bertanggung jawab terhadap data dan aturan bisnis aplikasi.

Pemeriksaan dapat dilakukan menggunakan PowerShell dari dalam folder `CharacterManagerFX`:

```powershell
Get-ChildItem .\src\main\java\com\unpri\charactermanager\model -Recurse -Filter *.java |
Select-String "javafx|javax.swing"
```

Hasil yang diharapkan: tidak ditemukan penggunaan import JavaFX maupun Java Swing di dalam package Model.

## Model API

Model terdiri dari tiga kelas utama:

**1. Character.java**

- `Character(String name, CharacterType type, int level)` — membuat karakter baru.
- `getName()` — mengambil nama karakter.
- `getType()` — mengambil tipe karakter.
- `getLevel()` — mengambil level karakter.

**2. CharacterType.java**

Menyediakan tipe karakter yang digunakan dalam aplikasi, sesuai implementasi Model.

**3. CharacterManager.java**

| Method | Fungsi |
|---|---|
| `addCharacter(Character)` | Menambahkan karakter |
| `isNameTaken(String)` | Memeriksa nama karakter yang sudah digunakan |
| `getAllCharacters()` | Mengambil daftar karakter |
| `getTotalCharacters()` | Menghitung jumlah karakter |
| `getAverageLevel()` | Menghitung rata-rata level karakter |

## Tabel Pengujian

Tabel berikut digunakan untuk mendokumentasikan pengujian aplikasi. Hasil nyata perlu disesuaikan dengan pengujian akhir.

| No. | Input / Skenario | Hasil yang Diharapkan | Hasil Nyata | Lapisan |
|---|---|---|---|---|
| 1 | Nama kosong | Input ditolak dan pesan validasi ditampilkan | Isi setelah pengujian | Controller / Model |
| 2 | Level 0 | Level tidak diterima | Isi setelah pengujian | Model |
| 3 | Level 100 | Level tidak diterima | Isi setelah pengujian | Model |
| 4 | Nama karakter duplikat | Penambahan ditolak | Isi setelah pengujian | Model / Controller |
| 5 | Nama dan data karakter valid | Karakter berhasil ditambahkan | Isi setelah pengujian | Controller / Model |
| 6 | Tombol Reset | Formulir kembali ke kondisi awal | Isi setelah pengujian | Controller / View |
| 7 | Daftar karakter kosong | Jumlah karakter 0 dan rata-rata level 0 | Isi setelah pengujian | Model / View |
| 8 | Beberapa karakter ditambahkan | Jumlah dan rata-rata level diperbarui | Isi setelah pengujian | Model / Controller / View |

## Kolaborasi Git

Pengembangan proyek menggunakan Git dan GitHub untuk mengelola perubahan kode dan dokumentasi.

Repository GitHub:

[KELOMPOK-9-character-manager-](https://github.com/jesypranisyabrbangun-prog/KELOMPOK-9-character-manager-)

Branch yang digunakan dalam pengembangan antara lain:

- `main`
- `feature/model`
- `feature/view`

Perubahan proyek dikelola melalui commit sesuai pekerjaan yang dilakukan. Informasi Pull Request dan strategi merge dapat ditambahkan berdasarkan riwayat aktual repository.

## Pembagian Kerja

Pengerjaan proyek dilakukan oleh satu orang, yaitu **Jesy Pranisya Br Bangun**.

Tanggung jawab pengerjaan meliputi:

- **Model:** membuat dan mengelola kelas karakter serta aturan validasi data.
- **View:** membuat tampilan aplikasi menggunakan JavaFX dan FXML.
- **Integrasi:** menghubungkan tampilan dengan Model melalui Controller.
- **Dokumentasi:** menyusun README dan dokumentasi proyek.
- **Git dan GitHub:** mengelola branch, commit, dan perubahan repository.

## Analisis Individu

**Jesy Pranisya Br Bangun**

Analisis individu disusun sebagai bagian dari tugas AP22. Pembahasan meliputi proses pengembangan Character Manager v0.7, penerapan pola MVC, penggunaan JavaFX dan FXML, pengelolaan Model, serta pengalaman dalam menggunakan Git dan GitHub.

Tautan Google Docs: **https://docs.google.com/document/d/1N7rkQWrFmwtkK8gWbp2Pp-gYZdf6c-bRA5p-fR2PNyU/edit?usp=sharing**
                  **https://docs.google.com/document/d/162Zq7YQOradwYDQGrkxziSq7WDutkLjUmp79We3APrQ/edit?usp=sharing**
                  **https://docs.google.com/document/d/1xTNVox_WdB-96RXFTjcLDZhWW2QMfeyA10iy1dPRDLg/edit?usp=sharing**

---

**Repository GitHub:**  
https://github.com/jesypranisyabrbangun-prog/KELOMPOK-9-character-manager-

**Versi Proyek:** v0.7
