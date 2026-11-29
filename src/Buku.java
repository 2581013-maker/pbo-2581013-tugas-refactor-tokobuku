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

    protected String slug() {
        return judul.toLowerCase().replace(' ', '-');
    }
}