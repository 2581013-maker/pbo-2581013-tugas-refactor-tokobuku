import java.util.ArrayList;

class Keranjang {
    private final ArrayList<Produk> semua = new ArrayList<>();
    private final ArrayList<Dikirim> dikirim = new ArrayList<>();
    private final ArrayList<Diunduh> diunduh = new ArrayList<>();

    void tambah(Produk produk) {
        produk.masukKe(this);
    }

    void tambahProduk(Produk p) {
        semua.add(p);
    }

    void tambahDikirim(Dikirim d) {
        dikirim.add(d);
    }

    void tambahDiunduh(Diunduh d) {
        diunduh.add(d);
    }

    ArrayList<Produk> getProduk() {
        return semua;
    }

    ArrayList<Diunduh> getDiunduh() {
        return diunduh;
    }

    int jumlah() {
        return semua.size();
    }

    int totalBelanja() {
        int total = 0;
        for (Produk p : semua) {
            total += p.hargaAkhir();
        }
        return total;
    }

    int totalBeratGram() {
        int totalBerat = 0;
        for (Dikirim d : dikirim) {
            totalBerat += d.getBeratGram();
        }
        return totalBerat;
    }
}
