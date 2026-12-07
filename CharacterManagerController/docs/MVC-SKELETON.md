\# MVC Skeleton — Character Manager v0.7



\## 1. Tujuan



Dokumen ini menjelaskan rancangan struktur awal aplikasi Character Manager v0.7 menggunakan pola Model-View-Controller (MVC).



Dokumen ini dibuat sebagai dokumentasi PR Skeleton untuk menjelaskan pembagian komponen dan hubungan antarbagian aplikasi.



\## 2. Struktur MVC



\### Model



Package: `com.unpri.charactermanager.model`



Komponen:

\- `Character.java`

\- `CharacterType.java`

\- `CharacterManager.java`



Tanggung jawab:

\- Menyimpan data karakter.

\- Mengatur aturan bisnis.

\- Melakukan validasi data.

\- Mengelola daftar karakter.



\### View



Lokasi: `src/main/resources/com/unpri/charactermanager/view/`



Komponen:

\- `CharacterView.fxml`



Tanggung jawab:

\- Menampilkan formulir karakter.

\- Menampilkan daftar karakter.

\- Menampilkan informasi jumlah dan rata-rata level.

\- Menyediakan tombol interaksi pengguna.



\### Controller



Package: `com.unpri.charactermanager.controller`



Komponen:

\- `CharacterController.java`



Tanggung jawab:

\- Menghubungkan View dengan Model.

\- Membaca input pengguna.

\- Menangani tombol Simpan dan Reset.

\- Memperbarui tampilan setelah data berubah.



\### Application



Komponen:

\- `CharacterManagerApp.java`



Tanggung jawab:

\- Menjalankan aplikasi JavaFX.

\- Memuat file FXML.

\- Menyiapkan integrasi aplikasi.



\## 3. Gambaran Struktur Proyek



```text

CharacterManagerFX/

├── pom.xml

├── README.md

├── CONTRACT.md

├── docs/

│   └── MVC-SKELETON.md

└── src/

&#x20;   └── main/

&#x20;       ├── java/

&#x20;       │   └── com/unpri/charactermanager/

&#x20;       │       ├── CharacterManagerApp.java

&#x20;       │       ├── model/

&#x20;       │       │   ├── Character.java

&#x20;       │       │   ├── CharacterType.java

&#x20;       │       │   └── CharacterManager.java

&#x20;       │       └── controller/

&#x20;       │           └── CharacterController.java

&#x20;       └── resources/

&#x20;           └── com/unpri/charactermanager/

&#x20;               └── view/

&#x20;                   └── CharacterView.fxml

```



\## 4. Alur Kerja MVC



1\. Pengguna memasukkan data karakter melalui View.

2\. Controller menerima input dari pengguna.

3\. Controller meneruskan data ke Model.

4\. Model melakukan validasi dan mengelola data karakter.

5\. Controller mengambil hasil pengolahan Model.

6\. View diperbarui untuk menampilkan informasi terbaru.



\## 5. Pembagian Tanggung Jawab



| Anggota | Peran | Tanggung Jawab |

|---|---|---|

| Jesy Pranisya Br Bangun | Ketua dan Model Manager | Model, aturan bisnis, validasi, dan pengujian Model |

| Den Gegana | View dan Controller Manager | FXML, antarmuka, Controller, dan integrasi |



\## 6. Teknologi



\- Java 17

\- JavaFX 21

\- Maven

\- FXML

\- Git dan GitHub



\## 7. Catatan



Dokumen ini merupakan dokumentasi rancangan struktur MVC untuk PR Skeleton susulan. Implementasi fitur aplikasi dikerjakan dan dia
