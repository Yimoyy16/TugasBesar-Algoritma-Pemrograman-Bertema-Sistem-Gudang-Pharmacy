public class BSTNode {
    String key;
    Obat data;
    BSTNode left, right;

    public BSTNode(Obat o) {
        this.key = o.kode;
        this.data = o;
    }
}
