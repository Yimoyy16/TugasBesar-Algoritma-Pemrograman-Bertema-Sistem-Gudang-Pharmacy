public class Obat {
    String kode;        // kode unik, contoh: OB001
    String nama;
    String kategori;
    int harga;          // dalam Rupiah
    int stok;           // jumlah unit
    String kedaluwarsa; // format yyyy-mm-dd (bisa dibandingkan secara leksikografis)

    public Obat(String kode, String nama, String kategori, int harga, int stok, String kedaluwarsa) {
        this.kode = kode;
        this.nama = nama;
        this.kategori = kategori;
        this.harga = harga;
        this.stok = stok;
        this.kedaluwarsa = kedaluwarsa;
    }

    @Override
    public String toString() {
        return String.format("%-6s %-22s %-15s Rp%,10d  Stok:%4d  ED:%s",
                kode, nama, kategori, harga, stok, kedaluwarsa);
    }
}
