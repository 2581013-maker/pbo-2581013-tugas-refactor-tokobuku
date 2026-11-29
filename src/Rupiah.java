final class Rupiah {
    private Rupiah() {}

    static String format(int angka) {
        return String.format("Rp%,d", angka).replace(',', '.');
    }
}
