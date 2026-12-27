import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/**
 * Graph tidak berarah untuk memodelkan jalur antar lokasi di gudang apotek.
 * Vertex = lokasi, Edge = jalur yang menghubungkan dua lokasi.
 * Adjacency List digunakan untuk menyimpan hubungan antar vertex.
 *
 * Catatan: nama lokasi dan koneksi di bawah merupakan simulasi proyek,
 * bukan denah fisik apotek yang sebenarnya.
 */
public class Graph {
    private final Map<String, List<String>> adjacency = new LinkedHashMap<>();

    public void addVertex(String lokasi) {
        adjacency.putIfAbsent(normalize(lokasi), new ArrayList<>());
    }

    // Graph tidak berarah: hubungan A-B juga berarti B-A.
    public void addEdge(String asal, String tujuan) {
        String a = normalize(asal);
        String b = normalize(tujuan);
        addVertex(a);
        addVertex(b);
        if (!adjacency.get(a).contains(b)) adjacency.get(a).add(b);
        if (!adjacency.get(b).contains(a)) adjacency.get(b).add(a);
    }

    public boolean containsVertex(String lokasi) {
        return adjacency.containsKey(normalize(lokasi));
    }

    public void tampilkanGraph() {
        System.out.println("\n--- JARINGAN LOKASI GUDANG APOTEK (ADJACENCY LIST) ---");
        for (Map.Entry<String, List<String>> entry : adjacency.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }

    // Breadth-First Search: menelusuri tetangga per tingkat.
    public List<String> bfs(String mulai) {
        String start = normalize(mulai);
        List<String> hasil = new ArrayList<>();
        if (!adjacency.containsKey(start)) return hasil;

        Set<String> visited = new HashSet<>();
        Queue<String> queue = new ArrayDeque<>();
        visited.add(start);
        queue.add(start);

        while (!queue.isEmpty()) {
            String current = queue.poll();
            hasil.add(current);
            for (String tetangga : adjacency.get(current)) {
                if (visited.add(tetangga)) queue.add(tetangga);
            }
        }
        return hasil;
    }

    // Depth-First Search: menelusuri satu cabang sedalam mungkin.
    public List<String> dfs(String mulai) {
        String start = normalize(mulai);
        List<String> hasil = new ArrayList<>();
        if (!adjacency.containsKey(start)) return hasil;
        Set<String> visited = new HashSet<>();
        dfsRec(start, visited, hasil);
        return hasil;
    }

    private void dfsRec(String current, Set<String> visited, List<String> hasil) {
        visited.add(current);
        hasil.add(current);
        for (String tetangga : adjacency.get(current)) {
            if (!visited.contains(tetangga)) dfsRec(tetangga, visited, hasil);
        }
    }

    // Jalur terpendek berdasarkan jumlah edge (bukan jarak meter).
    public List<String> shortestPath(String asal, String tujuan) {
        String start = normalize(asal);
        String end = normalize(tujuan);
        if (!adjacency.containsKey(start) || !adjacency.containsKey(end)) {
            return Collections.emptyList();
        }
        if (start.equals(end)) return new ArrayList<>(Collections.singletonList(start));

        Queue<String> queue = new ArrayDeque<>();
        Map<String, String> parent = new HashMap<>();
        Set<String> visited = new HashSet<>();
        queue.add(start);
        visited.add(start);

        while (!queue.isEmpty()) {
            String current = queue.poll();
            if (current.equals(end)) break;
            for (String tetangga : adjacency.get(current)) {
                if (visited.add(tetangga)) {
                    parent.put(tetangga, current);
                    queue.add(tetangga);
                }
            }
        }

        if (!visited.contains(end)) return Collections.emptyList();
        List<String> path = new ArrayList<>();
        for (String at = end; at != null; at = parent.get(at)) path.add(at);
        Collections.reverse(path);
        return path;
    }

    public List<String> getLocations() {
        return new ArrayList<>(adjacency.keySet());
    }

    private String normalize(String value) {
        return value == null ? "" : value.trim().toUpperCase();
    }
}
