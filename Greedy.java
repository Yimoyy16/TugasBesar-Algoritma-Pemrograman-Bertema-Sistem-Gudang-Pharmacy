import java.util.List;
import java.util.PriorityQueue;

/**
 * Algoritma Greedy: prioritas restock obat dengan anggaran terbatas.
 *
 * Setiap langkah memilih obat dengan prioritas tertinggi, yaitu stok paling sedikit
 * dan jika sama, kedaluwarsa paling dekat. Obat tersebut dibeli sebanyak mungkin
 * sesuai sisa anggaran. Ini adalah pendekatan greedy heuristik.
 */
public class Greedy {

    public static final int TARGET_STOK = 50; // stok minimum yang diinginkan

    public static void restock(List<Obat> daftar, long anggaran) {
        PriorityQueue<Obat> pq = new PriorityQueue<>((a, b) -> {
            if (a.stok != b.stok) return Integer.compare(a.stok, b.stok);
            return a.kedaluwarsa.compareTo(b.kedaluwarsa);
        });
        for (Obat o : daftar) {
            if (o.stok < TARGET_STOK) pq.add(o);
        }

        System.out.println("Obat di bawah stok minimum " + TARGET_STOK + ": " + pq.size() + " item");
        System.out.println("Rencana pembelian:");

        long total = 0;
        int jumlahItem = 0;
        while (!pq.isEmpty() && anggaran > 0) {
            Obat o = pq.poll();
            long butuh = TARGET_STOK - o.stok;
            long mampu = Math.min(butuh, anggaran / o.harga);
            if (mampu <= 0) continue;

            long biaya = mampu * o.harga;
            anggaran -= biaya;
            total += biaya;
            jumlahItem++;
            System.out.printf("  %-6s %-22s beli %4d unit  = Rp%,d%n", o.kode, o.nama, mampu, biaya);
        }
        System.out.printf("Total biaya: Rp%,d (%d jenis obat)%n", total, jumlahItem);
        System.out.printf("Sisa anggaran: Rp%,d%n", anggaran);
    }
}
