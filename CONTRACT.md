# CONTRACT.md
## Character Manager Sprint #7 — Kelompok 9

Dokumen ini berisi kesepakatan antara bagian Model, View, dan Controller dalam pengembangan aplikasi Character Manager menggunakan JavaFX dengan arsitektur MVC.

## 1. Struktur MVC

- **Model:** Mengelola data karakter dan aturan bisnis.
- **View:** Menampilkan antarmuka aplikasi menggunakan JavaFX dan FXML.
- **Controller:** Menghubungkan View dengan Model.

## 2. Model Contract

**Package:** `com.unpri.charactermanager.model`

### Character

Data karakter terdiri dari:

- `id`: int
- `name`: String
- `type`: CharacterType
- `level`: int
- `hitPoints`: int
- `attackPower`: int
- `mana`: int

Constructor:

- `Character(String name, CharacterType type, int level)`
- `Character(int id, String name, CharacterType type, int level, int hitPoints, int attackPower)`

Validasi:

- Nama tidak boleh null atau kosong.
- CharacterType wajib dipilih.
- Level harus berada pada rentang 1–99.
- HP dan Attack Power tidak boleh negatif pada constructor database.
- Mana tidak boleh negatif.

Method utama:

- `getId()`
- `getName()`
- `getType()`
- `getLevel()`
- `getHitPoints()`
- `getAttackPower()`
- `getMana()`
- `setId(int id)`
- `setMana(int mana)`
- `setLevel(int level)`
- `isAlive()`

### CharacterType

Jenis karakter:

- WARRIOR
- MAGE
- ARCHER
- HEALER

### CharacterManager

Bertanggung jawab mengelola daftar karakter menggunakan `ArrayList<Character>`.

Method:

- `addCharacter(Character character)` — menambahkan karakter dan menolak nama duplikat.
- `findByName(String name)` — mencari karakter berdasarkan nama.
- `isNameTaken(String name)` — memeriksa nama yang sudah digunakan tanpa membedakan huruf besar dan kecil.
- `removeCharacter(String name)` — menghapus karakter berdasarkan nama.
- `getTotalCharacters()` — menghitung jumlah karakter.
- `getAllCharacters()` — mengembalikan salinan daftar karakter.
- `getAverageLevel()` — menghitung rata-rata level, mengembalikan 0 jika daftar kosong.
- `findByType(CharacterType type)` — mencari karakter berdasarkan tipe.
- `findStrongest()` — mencari karakter dengan Attack Power tertinggi.

## 3. View Contract

**File FXML:** `CharacterView.fxml`

**Lokasi:** `src/main/resources/com/unpri/charactermanager/view/CharacterView.fxml`

**fx:controller:** `com.unpri.charactermanager.controller.CharacterController`

Komponen FXML:

| fx:id | Tipe Komponen | Fungsi |
|---|---|---|
| `countLabel` | Label | Menampilkan jumlah karakter |
| `nameField` | TextField | Input nama karakter |
| `typeCombo` | ComboBox | Memilih jenis karakter |
| `levelSpinner` | Spinner | Memilih level karakter |
| `messageLabel` | Label | Menampilkan pesan validasi |
| `cardsBox` | VBox | Menampilkan kartu karakter |
| `statusLabel` | Label | Menampilkan status aplikasi |
| `avgLevelLabel` | Label | Menampilkan rata-rata level |

Event tombol:

- `handleSave()` — menyimpan karakter.
- `handleReset()` — mengosongkan input.

## 4. Controller Contract

**Package:** `com.unpri.charactermanager.controller`

**Class:** `CharacterController`

Method:

- `initialize()` — mengatur komponen awal.
- `setManager(CharacterManager manager)` — menerima objek Model dari aplikasi utama.
- `handleSave()` — membaca input, memproses penyimpanan karakter,
