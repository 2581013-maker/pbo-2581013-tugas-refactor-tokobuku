class Toko {
    private final Keranjang keranjang = new Keranjang();
    private final StrukPrinter printer = new ConsoleStrukPrinter();
    private final EmailSender email = new EmailSender();
    private final FileRiwayat riwayat = new FileRiwayat();

    void tambah(Produk produk) {
        keranjang.tambah(produk);
    }


    void checkout(String pelanggan, String alamatEmail, MetodeBayar metode) {
        int total = keranjang.totalBelanja();
        int bayar = metode.totalBayar(total);

        printer.cetak(pelanggan, keranjang, metode, total, bayar);

        riwayat.simpan(pelanggan + ";" + keranjang.jumlah() + " buku;" + Rupiah.format(bayar));
        email.kirim(alamatEmail, "Terima kasih " + pelanggan + ", total bayar " + Rupiah.format(bayar));
    }
}
