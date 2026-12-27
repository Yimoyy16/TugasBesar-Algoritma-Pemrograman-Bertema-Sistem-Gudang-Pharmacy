import java.util.ArrayList;
import java.util.List;


public class PharmacyInventory {

    static List<Obat> daftar = new ArrayList<>();
    static BST bst = new BST();
    static Graph graph = new Graph();

    public static void main(String[] args) {
        for (Obat o : DataObat.dataAwal()) tambah(o);
        inisialisasiGraph();

        int pilih;
        do {
            System.out.println("\n===== SISTEM PENGELOLAAN GUDANG OBAT APOTEK =====");
            System.out.println("1. Tampilkan semua obat");
            System.out.println("2. Tambah data obat");
            System.out.println("3. Sorting (Bubble / Merge)");
            System.out.println("4. Searching (Linear / Binary)");
            System.out.println("5. Binary Search Tree (Search, Inorder, Predecessor, Successor)");
            System.out.println("6. Prioritas restock (Greedy)");
            System.out.println("7. Kompresi nama obat (Huffman)");
            System.out.println("8. Graph jalur lokasi gudang (BFS / DFS / Shortest Path)");
            System.out.println("0. Keluar");
            pilih = Input.bacaInt("Pilih menu: ");

            switch (pilih) {
                case 1: tampilList(daftar); break;
                case 2: menuTambah(); break;
                case 3: menuSorting(); break;
                case 4: menuSearching(); break;
                case 5: menuBST(); break;
                case 6: Greedy.restock(daftar, Input.bacaLong("Masukkan anggaran restock (Rp): ")); break;
                case 7: menuHuffman(); break;
                case 8: menuGraph(); break;
                case 0: System.out.println("Program selesai."); break;
                default: System.out.println("Menu tidak tersedia.");
            }
        } while (pilih != 0);
    }

    static void tambah(Obat o) {
        daftar.add(o);
        bst.insert(o);
    }

    static void tampilList(List<Obat> list) {
        System.out.println("Jumlah data: " + list.size());
        for (Obat o : list) System.out.println(o);
    }

    static void menuTambah() {
        System.out.println("\n--- TAMBAH DATA OBAT ---");
        String kode = Input.bacaString("Kode obat (contoh OB026): ").toUpperCase();
        if (kode.isEmpty() || bst.search(kode) != null) {
            System.out.println("Kode kosong atau sudah terdaftar.");
            return;
        }
        String nama = Input.bacaString("Nama obat: ");
        String kategori = Input.bacaString("Kategori: ");
        int harga = Input.bacaInt("Harga (Rp): ");
        int stok = Input.bacaInt("Stok: ");
        String ed = Input.bacaString("Tanggal kedaluwarsa (yyyy-mm-dd): ");
        tambah(new Obat(kode, nama, kategori, harga, stok, ed));
        System.out.println("Data berhasil ditambahkan.");
    }

    static void menuSorting() {
        System.out.println("\n--- SORTING ---");
        System.out.println("1. Bubble Sort");
        System.out.println("2. Merge Sort");
        int algo = Input.bacaInt("Pilih algoritma: ");
        if (algo != 1 && algo != 2) {
            System.out.println("Pilihan tidak valid.");
            return;
        }

        System.out.println("Urutkan berdasarkan:");
        System.out.println("1. Nama\n2. Harga\n3. Tanggal kedaluwarsa\n4. Stok\n5. Kode obat");
        int field = Input.bacaInt("Pilihan: ");
        if (field < 1 || field > 5) field = Sorting.F_NAMA;

        long t0 = System.nanoTime();
        List<Obat> hasil;
        if (algo == 1) {
            hasil = new ArrayList<>(daftar);
            Sorting.bubbleSort(hasil, field);
        } else {
            hasil = Sorting.mergeSort(daftar, field);
        }
        long t1 = System.nanoTime();

        tampilList(hasil);
        System.out.printf("Waktu eksekusi: %.3f ms%n", (t1 - t0) / 1e6);
    }

    static void menuSearching() {
        System.out.println("\n--- SEARCHING ---");
        System.out.println("1. Linear Search (berdasarkan nama)");
        System.out.println("2. Binary Search (berdasarkan kode obat)");
        int p = Input.bacaInt("Pilih: ");
        if (p == 1) {
            String kata = Input.bacaString("Kata kunci nama obat: ");
            List<Obat> hasil = Searching.linearSearch(daftar, kata);
            System.out.println("Ditemukan " + hasil.size() + " data.");
            tampilList(hasil);
        } else if (p == 2) {
            String kode = Input.bacaString("Kode obat yang dicari: ").toUpperCase();
            List<Obat> sorted = Sorting.mergeSort(daftar, Sorting.F_KODE); // binary search butuh data terurut
            int idx = Searching.binarySearchKode(sorted, kode);
            if (idx >= 0) System.out.println("Ditemukan: " + sorted.get(idx));
            else System.out.println("Obat dengan kode " + kode + " tidak ditemukan.");
        } else {
            System.out.println("Pilihan tidak valid.");
        }
    }

    static void menuBST() {
        System.out.println("\n--- BINARY SEARCH TREE (kunci: kode obat) ---");
        System.out.println("1. Search");
        System.out.println("2. Inorder (seluruh obat terurut)");
        System.out.println("3. Predecessor");
        System.out.println("4. Successor");
        int p = Input.bacaInt("Pilih: ");
        switch (p) {
            case 1: {
                Obat o = bst.search(Input.bacaString("Kode obat: ").toUpperCase());
                System.out.println(o != null ? "Ditemukan: " + o : "Tidak ditemukan.");
                break;
            }
            case 2: {
                List<Obat> out = new ArrayList<>();
                bst.inorder(out);
                tampilList(out);
                break;
            }
            case 3: {
                BSTNode n = bst.predecessor(Input.bacaString("Kode obat: ").toUpperCase());
                System.out.println(n != null ? "Predecessor: " + n.data : "Tidak ada predecessor.");
                break;
            }
            case 4: {
                BSTNode n = bst.successor(Input.bacaString("Kode obat: ").toUpperCase());
                System.out.println(n != null ? "Successor: " + n.data : "Tidak ada successor.");
                break;
            }
            default:
                System.out.println("Pilihan tidak valid.");
        }
    }


    // Membuat simulasi jaringan lokasi gudang apotek menggunakan Graph.
    static void inisialisasiGraph() {
        graph.addVertex("PENERIMAAN");
        graph.addVertex("GUDANG_UTAMA");
        graph.addVertex("RAK_ANALGESIK");
        graph.addVertex("RAK_ANTIBIOTIK");
        graph.addVertex("RAK_SUPLEMEN");
        graph.addVertex("RAK_ALKES");
        graph.addVertex("PENGEMASAN");

        graph.addEdge("PENERIMAAN", "GUDANG_UTAMA");
        graph.addEdge("GUDANG_UTAMA", "RAK_ANALGESIK");
        graph.addEdge("GUDANG_UTAMA", "RAK_ANTIBIOTIK");
        graph.addEdge("GUDANG_UTAMA", "RAK_SUPLEMEN");
        graph.addEdge("GUDANG_UTAMA", "RAK_ALKES");
        graph.addEdge("RAK_ANALGESIK", "PENGEMASAN");
        graph.addEdge("RAK_ANTIBIOTIK", "PENGEMASAN");
        graph.addEdge("RAK_SUPLEMEN", "PENGEMASAN");
        graph.addEdge("RAK_ALKES", "PENGEMASAN");
    }

    static void menuGraph() {
        System.out.println("\n--- GRAPH JALUR LOKASI GUDANG APOTEK ---");
        System.out.println("Daftar lokasi: " + graph.getLocations());
        System.out.println("1. Tampilkan hubungan lokasi (Adjacency List)");
        System.out.println("2. BFS - penelusuran melebar");
        System.out.println("3. DFS - penelusuran mendalam");
        System.out.println("4. Shortest Path - jalur dengan edge paling sedikit");
        int pilihan = Input.bacaInt("Pilih fitur Graph: ");

        if (pilihan == 1) {
            graph.tampilkanGraph();
        } else if (pilihan == 2 || pilihan == 3) {
            String mulai = Input.bacaString("Lokasi awal (contoh PENERIMAAN): ").toUpperCase();
            if (!graph.containsVertex(mulai)) {
                System.out.println("Lokasi tidak ditemukan. Periksa daftar lokasi.");
                return;
            }
            List<String> hasil = pilihan == 2 ? graph.bfs(mulai) : graph.dfs(mulai);
            System.out.println((pilihan == 2 ? "Urutan BFS: " : "Urutan DFS: ") + hasil);
        } else if (pilihan == 4) {
            String asal = Input.bacaString("Lokasi asal: ").toUpperCase();
            String tujuan = Input.bacaString("Lokasi tujuan: ").toUpperCase();
            if (!graph.containsVertex(asal) || !graph.containsVertex(tujuan)) {
                System.out.println("Lokasi asal atau tujuan tidak ditemukan.");
                return;
            }
            List<String> jalur = graph.shortestPath(asal, tujuan);
            if (jalur.isEmpty()) System.out.println("Tidak ada jalur yang menghubungkan lokasi tersebut.");
            else System.out.println("Jalur terpendek (" + (jalur.size() - 1) + " edge): " + String.join(" -> ", jalur));
        } else {
            System.out.println("Pilihan Graph tidak valid.");
        }
        System.out.println("Catatan: jalur merupakan simulasi dan shortest path dihitung berdasarkan jumlah edge.");
    }

    static void menuHuffman() {
        System.out.println("\n--- HUFFMAN CODING ---");
        Obat o = bst.search(Input.bacaString("Kode obat yang nama-nya akan dikompresi: ").toUpperCase());
        if (o == null) {
            System.out.println("Obat tidak ditemukan.");
            return;
        }
        Huffman.proses(o.nama);
    }
}
