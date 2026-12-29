# Challenge Design Pattern

Folder ini berisi implementasi tiga soal dari [Challenge Design Pattern - Soal.pdf](../Challenge%20Design%20Pattern%20-%20Soal.pdf), masing-masing satu untuk **Decorator**, **Facade**, dan **Object Adapter**. Nama class, operasi, tipe data, dan relasi mengikuti diagram soal; isi method dibuat sederhana agar alur pattern terlihat.

## Daftar Soal

| No. PDF | Soal | Pattern | Proyek |
| --- | --- | --- | --- |
| 1 | Pesanan Minuman | Decorator | [challenge-01-decorator](challenge-01-decorator/README.md) |
| 2 | Bioskop Rumah | Facade | [challenge-02-facade](challenge-02-facade/src/) |
| 7 | Sensor Suhu | Object Adapter | [challenge-07-object-adapter](challenge-07-object-adapter/src/) |

Ketiga proyek memakai JDK 17 atau lebih baru dan bisa dikompilasi terpisah. Setiap proyek memiliki class client sendiri (`KedaiClient`, `PenontonClient`, atau `MonitorClient`).

## Challenge 1 – Pesanan Minuman (Decorator)

**Soal PDF:** halaman 2.

Decorator menambahkan deskripsi dan harga pada minuman dengan membungkus objek `Minuman` lain. Tambahan dapat dirangkai tanpa mengubah `KopiHitam`.

### Diagram Class

```mermaid
classDiagram
    class KedaiClient {
        +main(args: String[])$
    }
    class Minuman {
        <<interface>>
        +getDeskripsi() String
        +getHarga() int
    }
    class KopiHitam {
        +getDeskripsi() String
        +getHarga() int
    }
    class TambahanMinuman {
        <<abstract>>
        #minuman : Minuman
        +TambahanMinuman(minuman: Minuman)
        +getDeskripsi() String
        +getHarga() int
    }
    class Susu {
        +Susu(minuman: Minuman)
        +getDeskripsi() String
        +getHarga() int
    }
    class GulaAren {
        +GulaAren(minuman: Minuman)
        +getDeskripsi() String
        +getHarga() int
    }
    KedaiClient ..> Minuman
    KopiHitam ..|> Minuman
    TambahanMinuman ..|> Minuman
    TambahanMinuman --> Minuman : minuman
    Susu --|> TambahanMinuman
    GulaAren --|> TambahanMinuman
```

### Jawaban Ringkas Soal

1. **Pattern:** Decorator.
2. **Kegunaan:** menambah pilihan minuman dan biaya secara bertahap, sambil tetap memakai interface `Minuman`.
3. **Urutan membuat class:** `Minuman` → `KopiHitam` → `TambahanMinuman` → `Susu` dan `GulaAren` → `KedaiClient`.
4. **Efek:** tambahan bisa disusun dan dikombinasikan tanpa menambah kombinasi class minuman dasar atau mengubah `KopiHitam`.

### Contoh Output

Harga tidak ditentukan di diagram; contoh ini memakai kopi Rp10000, susu Rp3000, dan gula aren Rp4000.

```text
Kopi Hitam = Rp10000
Kopi Hitam + Susu = Rp13000
Kopi Hitam + Susu + Gula Aren = Rp17000
```

Lihat detail implementasi dan perintah menjalankan di [README Challenge 1](challenge-01-decorator/README.md).

## Challenge 2 – Bioskop Rumah (Facade)

**Soal PDF:** halaman 3.

`BioskopRumah` menyediakan operasi sederhana untuk menyalakan subsistem saat mulai menonton dan mengembalikannya saat selesai. `PenontonClient` tidak perlu memanggil perangkat satu per satu.

### Diagram Class

```mermaid
classDiagram
    class PenontonClient {
        +main(args: String[])$
    }
    class BioskopRumah {
        -proyektor : Proyektor
        -speaker : Speaker
        -lampu : Lampu
        +BioskopRumah()
        +mulaiNonton()
        +selesaiNonton()
    }
    class Proyektor {
        +nyalakan()
        +matikan()
    }
    class Speaker {
        +nyalakan()
        +aturVolume(level: int)
        +matikan()
    }
    class Lampu {
        +redupkan()
        +terangkan()
    }
    PenontonClient ..> BioskopRumah
    BioskopRumah --> Proyektor : proyektor
    BioskopRumah --> Speaker : speaker
    BioskopRumah --> Lampu : lampu
```

### Jawaban Ringkas Soal

1. **Pattern:** Facade.
2. **Kegunaan:** menyederhanakan kendali bioskop rumah dengan menggabungkan operasi beberapa perangkat menjadi `mulaiNonton()` dan `selesaiNonton()`.
3. **Urutan membuat class:** `Proyektor`, `Speaker`, dan `Lampu` → `BioskopRumah` → `PenontonClient`.
4. **Efek:** client tidak perlu mengetahui atau mengatur urutan operasi perangkat secara langsung; urutan terpusat di Facade.

### Contoh Output

```text
Memulai pengalaman menonton:
Proyektor: menyala
Speaker: menyala
Speaker: volume 5
Lampu: redup
Mengakhiri pengalaman menonton:
Lampu: terang
Speaker: mati
Proyektor: mati
```

Urutan perangkat dan volume adalah pilihan implementasi sederhana karena diagram tidak menetapkan nilainya.

### Cara Menjalankan

Dari folder `challenge-02-facade` di PowerShell:

```powershell
javac --release 17 -d out src\Proyektor.java src\Speaker.java src\Lampu.java src\BioskopRumah.java src\PenontonClient.java
java -cp out PenontonClient
```

## Challenge 7 – Sensor Suhu (Object Adapter)

**Soal PDF:** halaman 8.

Client mengharapkan interface `SensorSuhu` dengan hasil Celsius. `SensorImpor` mengadaptasi `TermometerFahrenheit`, yang menghasilkan Fahrenheit, sementara `SensorLokal` langsung memenuhi interface target.

### Diagram Class

```mermaid
classDiagram
    class MonitorClient {
        +main(args: String[])$
    }
    class SensorSuhu {
        <<interface>>
        +getCelsius() double
    }
    class SensorLokal {
        +getCelsius() double
    }
    class SensorImpor {
        -termometer : TermometerFahrenheit
        +SensorImpor()
        +getCelsius() double
    }
    class TermometerFahrenheit {
        +getFahrenheit() double
    }
    MonitorClient ..> SensorSuhu
    SensorLokal ..|> SensorSuhu
    SensorImpor ..|> SensorSuhu
    SensorImpor *--> TermometerFahrenheit : termometer
```

### Jawaban Ringkas Soal

1. **Pattern:** Object Adapter.
2. **Kegunaan:** mengubah hasil termometer Fahrenheit menjadi Celsius melalui interface yang dimengerti monitor.
3. **Urutan membuat class:** `SensorSuhu` dan `TermometerFahrenheit` → `SensorLokal` dan `SensorImpor` → `MonitorClient`.
4. **Efek:** client menggunakan kontrak `SensorSuhu` yang sama untuk sensor lokal dan sensor impor, sedangkan konversi satuan berada di adapter.

### Contoh Output

Nilai sensor pada demo adalah contoh: sensor lokal menghasilkan 23.5 C dan termometer impor menghasilkan 77 F, yang dikonversi menjadi 25 C.

```text
Sensor lokal: 23.5 C
Sensor impor: 25.0 C
```

### Cara Menjalankan

Dari folder `challenge-07-object-adapter` di PowerShell:

```powershell
javac --release 17 -d out src\SensorSuhu.java src\SensorLokal.java src\TermometerFahrenheit.java src\SensorImpor.java src\MonitorClient.java
java -cp out MonitorClient
```

## Ringkasan Perbedaan Pattern

| Pattern | Masalah yang dijawab | Bentuk solusi di soal |
| --- | --- | --- |
| Decorator | Perlu menambah opsi pada objek | Wrapper minuman menambah deskripsi dan harga |
| Facade | Client perlu mengatur banyak langkah subsistem | `BioskopRumah` mengatur perangkat dengan operasi tingkat tinggi |
| Object Adapter | Interface atau format hasil objek lama tidak cocok | `SensorImpor` menerjemahkan Fahrenheit ke Celsius |
