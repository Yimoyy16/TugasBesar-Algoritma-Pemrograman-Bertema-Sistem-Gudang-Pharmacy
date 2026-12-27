import java.util.Comparator;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.TreeMap;

/**
 * Huffman Coding: pembentukan pohon, pembuatan kode, encoding, dan decoding.
 */
public class Huffman {

    // Membentuk pohon Huffman dari frekuensi karakter pada teks
    public static HuffmanNode buildTree(String teks) {
        Map<Character, Integer> freq = new TreeMap<>();
        for (char c : teks.toCharArray()) freq.merge(c, 1, Integer::sum);

        PriorityQueue<HuffmanNode> pq = new PriorityQueue<>(Comparator.comparingInt(n -> n.freq));
        for (Map.Entry<Character, Integer> e : freq.entrySet()) {
            pq.add(new HuffmanNode(e.getKey(), e.getValue()));
        }
        while (pq.size() > 1) {
            HuffmanNode a = pq.poll();
            HuffmanNode b = pq.poll();
            pq.add(new HuffmanNode(a, b));
        }
        return pq.poll();
    }

    // Membuat tabel kode dengan menelusuri pohon (kiri = 0, kanan = 1)
    public static void buildCodes(HuffmanNode n, String prefix, Map<Character, String> codes) {
        if (n.isLeaf()) {
            codes.put(n.ch, prefix.isEmpty() ? "0" : prefix);
            return;
        }
        buildCodes(n.left, prefix + "0", codes);
        buildCodes(n.right, prefix + "1", codes);
    }

    // Mencetak struktur pohon ke layar
    public static void cetakTree(HuffmanNode n, String indent, String label) {
        String isi = n.isLeaf() ? "'" + n.ch + "' (freq " + n.freq + ")" : "(freq " + n.freq + ")";
        System.out.println(indent + label + isi);
        if (!n.isLeaf()) {
            cetakTree(n.left, indent + "    ", "[0] ");
            cetakTree(n.right, indent + "    ", "[1] ");
        }
    }

    // ENCODING: mengubah teks menjadi deretan bit
    public static String encode(String teks, Map<Character, String> codes) {
        StringBuilder sb = new StringBuilder();
        for (char c : teks.toCharArray()) sb.append(codes.get(c));
        return sb.toString();
    }

    // DECODING: menelusuri pohon sesuai bit untuk mendapatkan kembali teks
    public static String decode(HuffmanNode root, String bits) {
        StringBuilder sb = new StringBuilder();
        HuffmanNode cur = root;
        for (char b : bits.toCharArray()) {
            cur = (b == '0') ? cur.left : cur.right;
            if (cur.isLeaf()) {
                sb.append(cur.ch);
                cur = root;
            }
        }
        return sb.toString();
    }

    // Menjalankan seluruh proses Huffman dan menampilkan hasilnya
    public static void proses(String teks) {
        System.out.println("Teks: \"" + teks + "\"");

        HuffmanNode root = buildTree(teks);
        System.out.println("\nPohon Huffman:");
        cetakTree(root, "", "");

        Map<Character, String> codes = new TreeMap<>();
        buildCodes(root, "", codes);
        System.out.println("\nTabel kode:");
        for (Map.Entry<Character, String> e : codes.entrySet()) {
            System.out.println("  '" + e.getKey() + "' -> " + e.getValue());
        }

        String encoded = encode(teks, codes);
        int bitAsli = teks.length() * 8;
        System.out.println("\nHasil encoding: " + encoded);
        System.out.printf("Ukuran: %d bit (ASCII %d bit), hemat %.1f%%%n",
                encoded.length(), bitAsli, 100.0 * (bitAsli - encoded.length()) / bitAsli);

        String hasilDecode = decode(root, encoded);
        System.out.println("Hasil decoding: \"" + hasilDecode + "\"");
        System.out.println("Verifikasi: " + (hasilDecode.equals(teks) ? "BERHASIL" : "GAGAL"));
    }
}
