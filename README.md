# Coffee Shop — Project PBO Kelompok 5 (versi sederhana)

Simulasi pemesanan makanan dan minuman di cafe (console). Seluruh kode hanya memakai materi Pertemuan 1–13 modul praktikum.

## Alur konsumen
1. Pilih jenis: makanan / minuman
2. Pilih **nama** menu (daftar hanya menampilkan nama)
3. Pilih atribut (makanan: porsi, pedas, lauk, topping; minuman: ukuran, penyajian, gula)
4. Harga satuan muncul sesuai atribut, lalu isi jumlah
5. Checkout: pilih diskon, struk dicetak (subtotal − diskon + pajak 10%)

Menu di katalog adalah **template** (nama + harga dasar + atribut default). Saat dipesan, menu disalin dengan `salin()`, atribut pilihan konsumen diisi lewat setter, dan harga dihitung oleh `hitungHarga()`.

## Konsep diskon
Interface `Diskon` punya 3 implementasi: `TanpaDiskon`, `DiskonPersen` (0–100), `DiskonNominal` (≥ 0, dibatasi subtotal). `Pesanan` menyimpan satu `Diskon`, dihitung sekali untuk seluruh pesanan. Pajak dihitung dari nilai setelah diskon.

## Class diagram
```mermaid
classDiagram
    class Menu {
        <<abstract>>
        -String namaMenu
        -double harga
        +setHarga(double)
        +salin() Menu
        +hitungHarga() double
        +getKeterangan() String
    }
    class Makanan { <<abstract>> -String kategoriRasa  -String porsi }
    class Minuman { <<abstract>> -String ukuran  -String penyajian }
    class MakananBerat { -String tingkatPedas  -String jenisLauk }
    class MakananRingan { -String topping }
    class MinumanCoffee { -String tingkatGula }
    class MinumanNonCoffee { -boolean soda }
    Menu <|-- Makanan
    Menu <|-- Minuman
    Makanan <|-- MakananBerat
    Makanan <|-- MakananRingan
    Minuman <|-- MinumanCoffee
    Minuman <|-- MinumanNonCoffee

    class Diskon { <<interface>> +hitungDiskon(double) double  +getNama() String }
    class TanpaDiskon
    class DiskonPersen
    class DiskonNominal
    Diskon <|.. TanpaDiskon
    Diskon <|.. DiskonPersen
    Diskon <|.. DiskonNominal

    class Pesanan { -String kodePesanan  -String namaPemesan  +PAJAK$ double }
    class ItemPesanan { -int jumlah }
    class Cafe { -ArrayList~Makanan~  -ArrayList~Minuman~  -ArrayList~Pesanan~ }

    Pesanan "1" *-- "1..*" ItemPesanan : composition
    ItemPesanan "*" --> "1" Menu : association
    Pesanan "*" --> "1" Diskon : association
    Cafe "1" o-- "*" Menu : aggregation
    Cafe "1" o-- "*" Pesanan : aggregation
```

## Pemetaan ke ketentuan UAS (GUI belum dikerjakan)
| UAS | Wujud di kode |
|---|---|
| 1a. ≥ 6 class domain + relasi | 7 class menu + `Pesanan`, `ItemPesanan`, `Cafe`, 3 `Diskon`; composition, association, aggregation (diagram di atas) |
| 1b. ≥ 3 prinsip SOLID | lihat bagian SOLID |
| 2a. Encapsulation, inheritance, polymorphism | atribut `private` + setter tervalidasi; hierarki 3 tingkat; `hitungHarga()` / `getKeterangan()` di-override dan dipanggil lewat `Menu` (`ItemPesanan.getHargaSatuan()`) |
| 2b. Abstract, interface, exception, collection | abstract `Menu`/`Makanan`/`Minuman`; interface `Diskon`; `DataTidakValidException` & `MenuTidakDitemukanException` ditangkap pada input dan alur pesanan; `ArrayList` |
| 3b. Logika bisnis di luar handler | semua data/perhitungan ada di `Cafe`, `Pesanan`, `Menu`. `AplikasiConsole` hanya input/output, jadi GUI nanti cukup memanggil `Cafe` yang sama |
| 4a. Program berjalan | sudah diuji end-to-end dan dengan input salah |

## Prinsip SOLID (untuk laporan)
- **S – Single Responsibility:** `AplikasiConsole` hanya I/O, `Cafe` mengelola data menu & pesanan, `Pesanan` menghitung total, tiap `Menu` menghitung harganya sendiri.
- **O – Open/Closed:** diskon baru (mis. `DiskonMember`) cukup `implements Diskon`; `Pesanan` tidak perlu diubah.
- **L – Liskov Substitution:** `ItemPesanan` memegang `Menu` dan memanggil `hitungHarga()`; semua subclass bisa menggantikannya tanpa mengubah perilaku yang diharapkan.
- **D – Dependency Inversion:** `Pesanan` bergantung pada interface `Diskon`, bukan `DiskonPersen`/`DiskonNominal`.

Catatan jujur: `pilihAtribut()` di `AplikasiConsole` memakai `instanceof`, jadi menambah subclass menu baru berarti menambah satu blok di sana (tidak sepenuhnya Open/Closed).

## Pemetaan ke modul praktikum
| Fitur | Pertemuan |
|---|---|
| class, object, constructor, `this` | 2–3 |
| `static final PAJAK`, array konstanta pilihan | 3, 6 |
| encapsulation + validasi di setter | 4 |
| `extends`, `super`, constructor chaining | 5 |
| override, `final` (`setHarga`) | 6 |
| overloading (`pilih`), upcasting, downcasting + `instanceof`, dynamic dispatch | 7 |
| abstract class & method | 9 |
| interface | 10 |
| try-catch-finally, custom exception | 11 |
| `ArrayList`, generics | 12 |
| composition / aggregation / association | 13 |

## Yang disederhanakan dari versi sebelumnya (36 → 18 file)
- Enum (7 file) → `String` + array pilihan/biaya di class terkait, divalidasi di setter.
- Repository, service, `KodePesananGenerator` (8 file) → satu class `Cafe`.
- 5 exception → 2 exception.
- Tanpa package, `switch`, `String.format`, `NumberFormat`, `Collections.unmodifiableList`, `LinkedHashMap`, method generik, `AtomicInteger`.

## Menjalankan
```bash
javac -d out src/*.java
java -cp out Main
```
Admin: password `admin123`. Konsumen: cukup isi nama.
