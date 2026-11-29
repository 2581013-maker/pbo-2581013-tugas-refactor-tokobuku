class EmailSender implements PengirimNotifikasi {
    public void kirim(String tujuan, String isi) {
        System.out.println("[EMAIL " + tujuan + "] " + isi);
    }
}
