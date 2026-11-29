class BukuCetak extends Buku implements Dikirim {
    private final int beratGram;

    BukuCetak(String judul, String penulis, int harga, int beratGram) {
        super(judul, penulis, harga);
        this.beratGram = beratGram;
    }

    private int ongkir() {
        int kelipatan = (beratGram + 499) / 500;
        return kelipatan * 5000;
    }

    @Override
    public int getBeratGram() {
        return beratGram;
    }

    @Override
    public int hargaAkhir() {
        return getHarga() + ongkir();
    }


    @Override
    public String keterangan() {
        return beratGram + " gram, ongkir " + Rupiah.format(ongkir());
    }
    @Override
    public void masukKe(Keranjang k) {
        k.tambahProduk(this);
        k.tambahDikirim(this);
    }

}
