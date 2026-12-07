\# Model Skeleton – Character Manager



\## 1. Tujuan



Dokumen ini menjelaskan rancangan struktur Model untuk aplikasi Character Manager menggunakan pola arsitektur Model-View-Controller (MVC).



Dokumen ini merupakan dokumentasi Skeleton Model susulan untuk menjelaskan rancangan dan tanggung jawab setiap class Model.



\## 2. Struktur Package



Package Model berada pada:



`com.unpri.charactermanager.model`



Struktur class:



```text

model/

├── Character.java

├── CharacterType.java

└── CharacterManager.java

```



\## 3. Rancangan Class



\### Character



Merepresentasikan satu karakter dalam aplikasi.



Tanggung jawab:

\- Menyimpan nama karakter.

\- Menyimpan tipe karakter.

\- Menyimpan level karakter.

\- Menyediakan akses terhadap data karakter.



\### CharacterType



Merepresentasikan jenis karakter yang tersedia dalam aplikasi.



Tanggung jawab:

\- Menentukan pilihan tipe karakter.

\- Menyediakan nilai tipe karakter yang konsisten.



\### CharacterManager



Mengelola kumpulan karakter dalam aplikasi.



Tanggung jawab:

\- Menambahkan karakter.

\- Memeriksa nama karakter yang sudah digunakan.

\- Mengambil seluruh data karakter.

\- Menghitung jumlah karakter.

\- Menyediakan perhitungan rata-rata level karakter.



\## 4. Hubungan Antarclass



\- `Character` menjadi representasi data setiap karakter.

\- `CharacterType` menentukan tipe karakter.

\- `CharacterManager` mengelola objek-objek `Character`.



\## 5. Batasan Model



Model bertanggung jawab terhadap data dan aturan bisnis aplikasi.



Model tidak boleh bergantung pada komponen JavaFX maupun Java Swing.



\## 6. Integrasi MVC



\- Model mengelola data dan aturan bisnis.

\- View menampilkan antarmuka pengguna.

\- Controller menghubungkan interaksi pengguna dengan Model dan View.



\## 7. Catatan



Dokumen ini merupakan PR Skeleton Model susulan. Implementasi dan pengembangan fitur Model telah dikerjakan melalui branch `feature/model`.

