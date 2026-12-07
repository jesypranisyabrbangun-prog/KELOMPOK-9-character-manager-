\# Controller Skeleton – Character Manager



\## 1. Tujuan



Dokumen ini menjelaskan rancangan struktur Controller untuk aplikasi Character Manager menggunakan pola arsitektur Model-View-Controller (MVC).



Dokumentasi ini merupakan bagian dari Skeleton Controller untuk menjelaskan tanggung jawab Controller dalam menghubungkan View dan Model.



\## 2. Struktur Package



Controller berada pada package:



`com.unpri.charactermanager.controller`



Struktur file:



```text

controller/

└── CharacterController.java

```



\## 3. Rancangan Class



\### CharacterController



`CharacterController` bertanggung jawab mengatur interaksi antara pengguna, View, dan Model.



Tanggung jawab:

\- Menghubungkan komponen FXML dengan kode Java menggunakan `@FXML`.

\- Menangani aksi tombol simpan dan reset.

\- Membaca input nama, tipe, dan level karakter.

\- Memanggil Model untuk menambahkan dan mengelola karakter.

\- Menampilkan pesan validasi atau status kepada pengguna.

\- Memperbarui tampilan daftar dan jumlah karakter.



\## 4. Interaksi dengan View



Controller menerima interaksi pengguna dari komponen pada `CharacterView.fxml`.



Komponen yang ditangani antara lain:

\- `nameField`

\- `typeCombo`

\- `levelSpinner`

\- `messageLabel`

\- `cardsBox`

\- `countLabel`

\- `statusLabel`



\## 5. Interaksi dengan Model



Controller menggunakan class Model untuk:

\- Membuat objek Character.

\- Menambahkan karakter melalui CharacterManager.

\- Memeriksa validitas data.

\- Mengambil daftar karakter.

\- Memperbarui informasi jumlah dan rata-rata level karakter.



\## 6. Batasan Controller



\- Controller tidak menyimpan aturan bisnis utama.

\- Validasi aturan bisnis tetap menjadi tanggung jawab Model.

\- Controller tidak menggantikan fungsi tampilan milik View.

\- Controller mengatur alur komunikasi antara View dan Model.



\## 7. Integrasi MVC



\- Model mengelola data dan aturan bisnis.

\- View menampilkan antarmuka pengguna.

\- Controller mengatur interaksi pengguna serta komunikasi antara Model dan View.



\## 8. Catatan



Dokumen ini merupakan dokumentasi Skeleton Controller. Implementasi Controller dilakukan melalui `CharacterController.java` pada pengembangan aplikasi Character Manager.

