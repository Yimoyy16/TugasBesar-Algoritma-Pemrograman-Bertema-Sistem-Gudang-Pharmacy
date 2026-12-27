/**
 * Simpul pada pohon Huffman.
 * Simpul daun menyimpan karakter, simpul internal menyimpan jumlah frekuensi anak-anaknya.
 */
public class HuffmanNode {
    char ch;
    int freq;
    HuffmanNode left, right;

    // Konstruktor simpul daun
    public HuffmanNode(char c, int f) {
        this.ch = c;
        this.freq = f;
    }

    // Konstruktor simpul internal
    public HuffmanNode(HuffmanNode l, HuffmanNode r) {
        this.left = l;
        this.right = r;
        this.freq = l.freq + r.freq;
    }

    public boolean isLeaf() {
        return left == null && right == null;
    }
}
