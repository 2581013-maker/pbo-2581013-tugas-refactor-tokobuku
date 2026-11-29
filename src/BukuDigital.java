class BukuDigital extends Buku implements Diunduh {
    private final double ukuranMB;

    BukuDigital(String judul, String penulis, int harga, double ukuranMB) {
        super(judul, penulis, harga);
        this.ukuranMB = ukuranMB;
    }

    @Override
    public String linkUnduh() {
        return "https://toko.buku/ebook/" + slug();
    }

    @Override
    public int hargaAkhir() {
        return getHarga() * 80 / 100;
    }

    @Override
    public String keterangan() {
        return ukuranMB + " MB, diskon 20%";
    }

    @Override
    public void masukKe(Keranjang k) {
        k.tambahProduk(this);
        k.tambahDiunduh(this);
    }
}
