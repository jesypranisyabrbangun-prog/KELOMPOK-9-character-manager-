\# View Skeleton – Character Manager



\## 1. Tujuan



Dokumen ini menjelaskan rancangan struktur View untuk aplikasi Character Manager menggunakan pola arsitektur Model-View-Controller (MVC).



Dokumentasi ini dibuat sebagai bagian dari Skeleton View untuk menjelaskan tanggung jawab dan rancangan antarmuka pengguna.



\## 2. Struktur Package



File View berada pada:



`src/main/resources/com/unpri/charactermanager/view/`



Struktur file:



```text

view/

└── CharacterView.fxml

```



\## 3. Rancangan Antarmuka



`CharacterView.fxml` merupakan file antarmuka JavaFX yang digunakan untuk menampilkan aplikasi Character Manager.



Komponen antarmuka meliputi:



\- Label untuk menampilkan jumlah karakter.

\- TextField untuk memasukkan nama karakter.

\- ComboBox untuk memilih tipe karakter.

\- Spinner untuk menentukan level karakter.

\- Button untuk menyimpan dan mereset input.

\- Label untuk menampilkan pesan validasi.

\- Container untuk menampilkan daftar karakter.

\- Label untuk menampilkan informasi status.



\## 4. Tanggung Jawab View



View bertanggung jawab untuk:



\- Menampilkan antarmuka aplikasi.

\- Menyediakan komponen input pengguna.

\- Menampilkan daftar karakter.

\- Menampilkan informasi jumlah karakter dan status aplikasi.

\- Menampilkan pesan yang diberikan oleh Controller.



\## 5. Batasan View



\- View tidak mengelola aturan bisnis aplikasi.

\- View tidak melakukan pengolahan data Model secara langsung.

\- Interaksi pengguna diteruskan kepada Controller.

\- Tampilan dibuat menggunakan JavaFX dan FXML.



\## 6. Integrasi MVC



\- Model mengelola data dan aturan bisnis.

\- View menampilkan antarmuka pengguna.

\- Controller menghubungkan interaksi pengguna dengan Model dan View.



\## 7. Catatan



Dokumen ini merupakan dokumentasi Skeleton View. Implementasi antarmuka pengguna dilakukan melalui file `CharacterView.fxml` pada pengembangan View aplikasi Character Manager.

