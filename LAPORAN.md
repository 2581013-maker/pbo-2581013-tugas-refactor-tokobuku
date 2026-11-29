# Laporan Refactor Toko Buku

Program awal (`TokoBukuKotor.java`) berjalan benar tetapi melanggar kelima prinsip SOLID. Refactor dilakukan bertahap, satu prinsip per commit, dengan keluaran struk yang tetap sama persis.

---

## S: Single Responsibility Principle

**(a) Kutipan kode awal:**

```java
class Toko {
    ArrayList<Buku> keranjang = new ArrayList<>();
    EmailSender email = new EmailSender();
    FileRiwayat riwayat = new FileRiwayat();
    // ... hitungOngkir, hargaAkhir, keterangan, checkout (cetak struk, format rupiah, simpan riwayat, kirim email)
}
```

**(b) Masalah:**
Class `Toko` mengurus terlalu banyak hal sekaligus: menyimpan isi keranjang, menghitung ongkir dan harga akhir, memformat angka menjadi rupiah, mencetak struk, menyimpan riwayat, dan mengirim email. Akibatnya `Toko` punya banyak alasan untuk berubah. Jika format struk diganti, jika format rupiah diubah, atau jika aturan keranjang berubah, class yang sama harus ikut diedit.

**(c) Perbaikan:**
Tanggung jawab dipecah menjadi:

- `Keranjang`: menyimpan produk dan menghitung total belanja serta total berat.
- `ConsoleStrukPrinter` (implementasi interface `StrukPrinter`): khusus mencetak struk ke konsol.
- `Rupiah`: khusus memformat angka menjadi `Rp120.000`.
- `Toko`: hanya mengatur alur checkout dan mendelegasikan pekerjaan ke class di atas.

---

## O: Open/Closed Principle

**(a) Kutipan kode awal:** <!-- CEK: sesuaikan dengan kode asli -->

```java
String keterangan() {
    if (jenis.equals("CETAK")) {
        return beratGram + " gram, ongkir Rp" + ongkir;
    } else if (jenis.equals("DIGITAL")) {
        return ukuranMB + " MB, diskon 20%";
    } else if (jenis.equals("AUDIO")) {
        return durasiMenit + " menit, diskon 10%";
    }
}
```

**(b) Masalah:**
Harga akhir, ongkir, dan keterangan ditentukan oleh rantai `if`/`switch` yang memeriksa field `jenis` (`"CETAK"`, `"DIGITAL"`, `"AUDIO"`). Setiap kali ada jenis buku baru (misalnya buku langganan), saya harus membuka dan mengubah kode yang sudah berjalan di banyak tempat. Hal ini rawan lupa mengubah salah satu tempat dan menimbulkan bug. Class tidak tertutup untuk modifikasi.

**(c) Perbaikan:**
Field `jenis` dan semua `if`/`switch` dihapus. `Buku` dijadikan induk, dan setiap jenis menjadi subclass dengan perilakunya sendiri: `BukuCetak`, `BukuDigital`, dan `BukuAudio`. Masing-masing meng-override `hargaAkhir()` dan `keterangan()`. Untuk menambah jenis baru, cukup membuat subclass baru tanpa mengubah kode yang sudah ada. Pola yang sama dipakai untuk metode bayar lewat interface `MetodeBayar` dengan implementasi seperti `EWallet`.

---

## L: Liskov Substitution Principle

**(a) Kutipan kode awal:** <!-- CEK: sesuaikan dengan kode asli -->

```java
public int getBeratGram() {
    if (jenis.equals("DIGITAL")) {
        throw new UnsupportedOperationException("Buku digital tidak punya berat");
    }
    return beratGram;
}
```

**(b) Masalah:**
`Buku` mengimplementasikan `Produk`, sehingga semua `Buku` dianggap bisa diperlakukan sama. Namun jika `getBeratGram()` dipanggil pada buku digital atau audio, program melempar `UnsupportedOperationException`. Subclass atau implementasi tidak bisa menggantikan tipe induknya dengan aman, sehingga kode yang memakai `Produk` harus memeriksa jenisnya dulu sebelum memanggil metode. Ini melanggar LSP.

**(c) Perbaikan:**
Metode yang tidak berlaku untuk semua jenis dikeluarkan dari tipe dasar `Produk`. Berat hanya ada pada produk yang memang punya berat (`BukuCetak` lewat interface `Dikirim`), dan link unduh hanya ada pada produk yang bisa diunduh (`BukuDigital` dan `BukuAudio` lewat interface `Diunduh`). Tidak ada lagi metode yang melempar `UnsupportedOperationException`, sehingga setiap subtipe dapat dipakai di tempat `Produk` tanpa kejutan.

---

## I: Interface Segregation Principle

**(a) Kutipan kode awal:**

```java
interface Produk {
    String getJudul();
    String getPenulis();
    int getHarga();
    int getBeratGram();      // hanya masuk akal untuk buku cetak
    String linkUnduh();      // hanya masuk akal untuk buku digital & audio
    int getDurasiMenit();    // hanya masuk akal untuk buku audio
}
```

**(b) Masalah:**
Interface `Produk` terlalu gemuk. Setiap class yang mengimplementasikannya dipaksa memiliki `getBeratGram()`, `linkUnduh()`, dan `getDurasiMenit()` walaupun tidak relevan. Buku digital dipaksa punya berat, dan buku cetak dipaksa punya link unduh. Class yang hanya butuh sebagian metode tetap bergantung pada seluruh interface.

**(c) Perbaikan:**
Interface dipecah menjadi interface kecil yang spesifik:

- `Produk`: hanya `getJudul()`, `getPenulis()`, dan `getHarga()` (yang dimiliki semua produk).
- `Dikirim`: berisi `getBeratGram()`, hanya diimplementasikan buku yang bisa dikirim (`BukuCetak`).
- `Diunduh`: berisi `linkUnduh()`, hanya diimplementasikan buku yang bisa diunduh (`BukuDigital`, `BukuAudio`).

Dengan begini, hitungan berat kiriman hanya berurusan dengan `Dikirim`, dan daftar link unduh hanya berurusan dengan `Diunduh`.

---

## D: Dependency Inversion Principle

**(a) Kutipan kode awal:**

```java
class Toko {
    ArrayList<Buku> keranjang = new ArrayList<>();
    EmailSender email = new EmailSender();
    FileRiwayat riwayat = new FileRiwayat();
    // ...
}
```

**(b) Masalah:**
`Toko` (modul tingkat tinggi) membuat sendiri objek `EmailSender` dan `FileRiwayat` (modul tingkat rendah) dengan `new`. Akibatnya `Toko` terikat erat pada cara penyimpanan riwayat ke file dan cara pengiriman notifikasi lewat email. Mengganti penyimpanan ke database atau notifikasi ke WhatsApp berarti mengedit `Toko`, dan `Toko` juga sulit diuji karena tidak bisa memakai tiruan.

**(c) Perbaikan:**
Dibuat abstraksi `PenyimpanRiwayat` dan `PengirimNotifikasi` (interface), serta `StrukPrinter` untuk pencetakan. `FileRiwayat` dan `EmailSender` kini mengimplementasikan interface tersebut. Class `Toko` menerimanya lewat **constructor** dengan tipe parameter berupa interface, sehingga tidak ada lagi `new` di dalam `Toko`. Hanya `main` di class `TokoBukuSolid` yang memanggil `new` untuk merakit objek-objek tersebut.

---

## Bagian yang tidak perlu diberi abstraksi (YAGNI/KISS)

Menurut saya, bagian yang tidak perlu diberi abstraksi adalah `Rupiah` (format angka) dan perhitungan total belanja di `Keranjang`. Keduanya sederhana, hanya satu cara kerjanya, dan tidak ada kebutuhan nyata untuk menggantinya dengan versi lain, sehingga membuat interface seperti `PemformatMata Uang` hanya akan menambah file dan kerumitan tanpa manfaat (YAGNI dan KISS). Hal yang sama berlaku untuk `Buku` dan `Produk` pada level dasar: saya tidak menambahkan hierarki atau interface tambahan di luar kebutuhan tiga jenis buku dan satu metode bayar yang ada sekarang. Abstraksi baru layak ditambahkan ketika kebutuhan variasinya benar-benar muncul, misalnya saat toko mendukung mata uang lain.
