class BukuAudio extends Buku implements Diunduh {
    private final int durasiMenit;

    BukuAudio(String judul, String penulis, int harga, int durasiMenit) {
        super(judul, penulis, harga);
        this.durasiMenit = durasiMenit;
    }

    @Override
    public String linkUnduh() {
        return "https://toko.buku/audio/" + slug();
    }

    @Override
    public int hargaAkhir() {
        return getHarga() * 90 / 100;
    }

    @Override
    public String keterangan() {
        return durasiMenit + " menit, diskon 10%";
    }

    @Override
    public void masukKe(Keranjang k) {
        k.tambahProduk(this);
        k.tambahDiunduh(this);
    }
}
