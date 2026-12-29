# Decorator – Pesanan Minuman

Decorator membungkus objek yang mengimplementasikan interface yang sama, lalu menambahkan perilaku tanpa mengubah class objek dasarnya.

**Kasus:** Kedai menyediakan kopi hitam dengan tambahan susu dan gula aren. Setiap tambahan membungkus minuman sebelumnya dan menambah deskripsi serta harga.

## Soal

Implementasi ini mengikuti diagram **Challenge 1 – Pesanan Minuman** pada PDF. Class dan relasinya dipertahankan: `KopiHitam` mengimplementasikan `Minuman`, sedangkan `Susu` dan `GulaAren` memperluas `TambahanMinuman`.

## Solusi

`Minuman` menjadi interface bersama untuk minuman dasar maupun tambahan:

```java
public interface Minuman {
    String getDeskripsi();

    int getHarga();
}
```

`TambahanMinuman` menyimpan objek `Minuman` dan meneruskan kedua operasi. Subclass-nya menambahkan deskripsi dan harga masing-masing:

```java
Minuman kopi = new KopiHitam();
Minuman kopiSusu = new Susu(kopi);
Minuman kopiSusuGulaAren = new GulaAren(kopiSusu);
```

Setiap tambahan dapat disusun di atas minuman atau tambahan lain. `KedaiClient` hanya perlu berinteraksi dengan tipe `Minuman`.

## Diagram Class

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

## Pemetaan Komponen

| Peran pattern | Class |
| --- | --- |
| Component | `Minuman` |
| Concrete Component | `KopiHitam` |
| Decorator dasar | `TambahanMinuman` |
| Concrete Decorator | `Susu`, `GulaAren` |
| Client | `KedaiClient` |

## Struktur Folder

```text
challenge-01-decorator/
├── README.md
└── src/
    ├── GulaAren.java
    ├── KedaiClient.java
    ├── KopiHitam.java
    ├── Minuman.java
    ├── Susu.java
    └── TambahanMinuman.java
```

## Harga dan Output

Diagram tidak menentukan harga. Untuk demonstrasi, implementasi ini memakai harga kopi Rp10000, tambahan susu Rp3000, dan gula aren Rp4000.

```text
Kopi Hitam = Rp10000
Kopi Hitam + Susu = Rp13000
Kopi Hitam + Susu + Gula Aren = Rp17000
```

## Cara Menjalankan

Gunakan JDK 17 atau lebih baru. Dari folder `challenge-01-decorator`, jalankan di PowerShell:

```powershell
javac --release 17 -d out src\Minuman.java src\KopiHitam.java src\TambahanMinuman.java src\Susu.java src\GulaAren.java src\KedaiClient.java
java -cp out KedaiClient
```
