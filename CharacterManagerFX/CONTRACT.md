# CONTRACT — Character Manager v0.7

## 1. Model (Milik: Jesy Pranisya Br Bangun)

**Package:** `com.unpri.charactermanager.model`

| Class | Anggota yang Dipakai Controller |
|---|---|
| Character | `new Character(name, type, level)` → `IllegalArgumentException` jika nama kosong, type null, atau level di luar 1–99 |
| Character | `getName()`, `getType()`, `getLevel()`, `getHitPoints()`, `getAttackPower()` |
| CharacterType | Enum yang sama persis dengan v0.6 |
| CharacterManager | `boolean addCharacter(Character)` → false jika duplikat |
| CharacterManager | `ArrayList getAllCharacters()` → mengembalikan salinan daftar karakter |
| CharacterManager | `int getTotalCharacters()` |
| CharacterManager | `boolean isNameTaken(String)` |
| CharacterManager | `double getAverageLevel()` → 0 bila daftar kosong |

### Kebutuhan Controller → Method Model

| Kebutuhan | Method |
|---|---|
| Menolak nama duplikat | `isNameTaken(name)` |
| Membuat karakter dari input | `new Character(name, type, level)` |
| Menyimpan karakter | `addCharacter(c)` |
| Menampilkan kartu karakter | `getAllCharacters()` + getter Character |
| Menampilkan jumlah karakter | `getTotalCharacters()` |
| Menampilkan rata-rata level | `getAverageLevel()` |

**Aturan Model:**
1. Model tidak boleh mengimpor `javafx.*` maupun `javax.swing.*`.
2. Model v0.6 tidak diubah, kecuali menambahkan `getAverageLevel()` apabila belum tersedia.
3. Aturan bisnis dan validasi Model tetap mengikuti versi v0.6.
4. Model Manager bertanggung jawab menjaga konsistensi data dan aturan bisnis.

## 2. View / FXML (Milik: Den Gegana)

**Berkas:** `src/main/resources/com/unpri/charactermanager/view/CharacterView.fxml`

**fx:controller:** `com.unpri.charactermanager.view.CharacterController`

| fx:id | Tipe Node | Fungsi |
|---|---|---|
| `nameField` | TextField | Input nama karakter |
| `typeCombo` | ComboBox | Pilihan CharacterType |
| `levelSpinner` | Spinner | Input level karakter |
| `messageLabel` | Label | Menampilkan pesan error atau sukses |
| `cardsBox` | VBox | Wadah kartu karakter |
| `countLabel` | Label | Menampilkan jumlah karakter |
| `avgLevelLabel` | Label | Menampilkan rata-rata level |
| `statusLabel` | Label | Menampilkan ringkasan status di bagian bawah |

### Tombol dan Event

| Tombol | onAction | Fungsi |
|---|---|---|
| Simpan | `#handleSave` | Menyimpan karakter |
| Reset | `#handleReset` | Mengosongkan input |

**Aturan View:**
1. View menggunakan JavaFX FXML.
2. Nama `fx:id` harus sama dengan yang tercantum dalam kontrak.
3. Nama event `onAction` harus sesuai dengan method Controller.
4. View bertanggung jawab terhadap tampilan dan susunan komponen aplikasi.

## 3. Controller (Milik: Den Gegana)

**Class:** `com.unpri.charactermanager.view.CharacterController`

| Method | Keterangan |
|---|---|
| `initialize()` | Mengisi typeCombo dan mengatur Spinner |
| `setManager(CharacterManager)` | Menerima objek CharacterManager dari CharacterManagerApp |
| `handleSave()` | Membaca input, melakukan validasi, menyimpan karakter ke Model, kemudian memanggil refreshList() |
| `handleReset()` | Mengosongkan input dan pesan |
| `refreshList()` | Memperbarui kartu karakter, countLabel, dan avgLevelLabel |

**Aturan Controller:**
1. Controller menghubungkan View dengan Model.
2. Controller menggunakan anotasi `@FXML` untuk komponen FXML.
3. Validasi bisnis utama tetap menjadi tanggung jawab Model.
4. Controller tidak boleh menghitung rata-rata level sendiri karena perhitungan dilakukan oleh Model.
5. Setelah karakter berhasil disimpan, tampilan harus diperbarui melalui `refreshList()`.

## 4. Aturan Perubahan

1. Perubahan nama `fx:id` atau method wajib melalui Pull Request yang disetujui kedua anggota kelompok.
2. Pull Request yang mengubah kontrak diberi label `contract`.
3. Setiap anggota bekerja pada branch sesuai peran dan tanggung jawabnya.
4. Setiap anggota hanya mengubah file sesuai tanggung jawab yang telah disepakati.
5. Tidak diperbolehkan melakukan commit langsung ke branch `main`.
6. Semua perubahan kode harus diajukan melalui Pull Request.
7. Setiap Pull Request harus diperiksa dan mendapatkan persetujuan anggota lainnya sebelum digabungkan.
8. Jika terdapat konflik atau perubahan yang memengaruhi pekerjaan anggota lain, penyelesaiannya harus dibicarakan bersama.

## 5. Pembagian Tugas Kelompok

Kelompok 9 terdiri dari dua orang anggota. Karena jumlah anggota hanya dua orang, salah satu anggota merangkap dua peran agar seluruh bagian pengembangan aplikasi dapat diselesaikan.

| No. | Nama Anggota | NIM | Jabatan / Peran | Tanggung Jawab |
|---|---|---|---|---|
| 1 | Jesy Pranisya Br Bangun | 253303621230 | Ketua Kelompok dan Model Manager | Mengatur koordinasi kelompok, mengelola repository GitHub, mengerjakan Model, menjaga aturan bisnis, melakukan pengujian Model, serta membantu proses review dan integrasi proyek. |
| 2 | Den Gegana | 253303621242 | View Manager dan Controller Manager | Membuat tampilan aplikasi menggunakan FXML, mengatur komponen antarmuka melalui Scene Builder, membuat Controller, menghubungkan View dengan Model, serta menguji interaksi aplikasi. |

### Pembagian Branch GitHub

| No. | Nama Anggota | Branch | Bagian yang Dikerjakan |
|---|---|---|---|
| 1 | Jesy Pranisya Br Bangun | `feature/model` | Character, CharacterType, CharacterManager, dan ModelCheck |
| 2 | Den Gegana | `feature/view` | CharacterView.fxml |
| 3 | Den Gegana | `feature/controller` | pom.xml, CharacterManagerApp.java, dan CharacterController.java |

## 6. Kesepakatan Akhir

Kontrak ini menjadi pedoman kerja bersama dalam pengembangan Character Manager v0.7. Kedua anggota kelompok sepakat mengikuti pembagian tugas, aturan penamaan komponen, method, struktur proyek, serta aturan kolaborasi Git yang telah ditentukan.

Setiap perubahan terhadap kesepakatan ini harus dibicarakan dan disetujui oleh kedua anggota melalui Pull Request agar integrasi antara Model, View, dan Controller tetap berjalan dengan baik.

**Disepakati oleh:**

| Ketua Kelompok / Model Manager | View & Controller Manager |
|---|---|
| Jesy Pranisya Br Bangun | Den Gegana |
| NIM: 253303621230 | NIM: 253303621242 |