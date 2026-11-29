abstract class Buku implements Produk {
    protected String judul;
    protected String penulis;
    protected int harga;

    Buku(String judul, String penulis, int harga) {
        this.judul = judul;
        this.penulis = penulis;
        this.harga = harga;
    }

    public String getJudul() {
        return judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public int getHarga() {
        return harga;
    }

    // dibuat di tiap jenis buku
    abstract int hargaAkhir();
    abstract String keterangan();
    abstract String jenis();   // SEMENTARA, dihapus di Commit 6

    // SEMENTARA: default melempar exception, dihapus di Commit 5
    public int getBeratGram() {
        throw new UnsupportedOperationException(judul + " tidak punya berat");
    }

    public String linkUnduh() {
        throw new UnsupportedOperationException(judul + " tidak bisa diunduh");
    }

    public int getDurasiMenit() {
        throw new UnsupportedOperationException(judul + " bukan buku audio");
    }

    protected String slug() {
        return judul.toLowerCase().replace(' ', '-');
    }
}
