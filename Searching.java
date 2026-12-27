import java.util.ArrayList;
import java.util.List;

/**
 * Algoritma searching: Linear Search dan Binary Search.
 */
public class Searching {

    // LINEAR SEARCH: mencari obat yang namanya mengandung kata kunci
    public static List<Obat> linearSearch(List<Obat> daftar, String kata) {
        List<Obat> hasil = new ArrayList<>();
        String k = kata.toLowerCase();
        for (Obat o : daftar) {
            if (o.nama.toLowerCase().contains(k)) hasil.add(o);
        }
        return hasil;
    }

    // BINARY SEARCH: mengembalikan indeks kode pada list yang sudah terurut berdasarkan kode, atau -1
    public static int binarySearchKode(List<Obat> sorted, String kode) {
        int lo = 0, hi = sorted.size() - 1;
        while (lo <= hi) {
            int mid = (lo + hi) >>> 1;
            int c = sorted.get(mid).kode.compareTo(kode);
            if (c == 0) return mid;
            if (c < 0) lo = mid + 1;
            else hi = mid - 1;
        }
        return -1;
    }
}
