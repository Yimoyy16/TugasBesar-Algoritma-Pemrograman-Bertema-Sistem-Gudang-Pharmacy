import java.util.List;

public class BST {
    BSTNode root;

    // INSERT: mengembalikan false jika kode sudah ada
    public boolean insert(Obat o) {
        if (root == null) {
            root = new BSTNode(o);
            return true;
        }
        BSTNode cur = root;
        while (true) {
            int c = o.kode.compareTo(cur.key);
            if (c == 0) return false;
            if (c < 0) {
                if (cur.left == null) { cur.left = new BSTNode(o); return true; }
                cur = cur.left;
            } else {
                if (cur.right == null) { cur.right = new BSTNode(o); return true; }
                cur = cur.right;
            }
        }
    }

    // SEARCH: mengembalikan data obat atau null
    public Obat search(String key) {
        BSTNode cur = root;
        while (cur != null) {
            int c = key.compareTo(cur.key);
            if (c == 0) return cur.data;
            cur = (c < 0) ? cur.left : cur.right;
        }
        return null;
    }

    // INORDER: kiri -> akar -> kanan, hasilnya terurut berdasarkan kode
    public void inorder(List<Obat> out) {
        inorderRec(root, out);
    }

    private void inorderRec(BSTNode n, List<Obat> out) {
        if (n == null) return;
        inorderRec(n.left, out);
        out.add(n.data);
        inorderRec(n.right, out);
    }

    // PREDECESSOR: kunci terbesar yang lebih kecil dari key
    public BSTNode predecessor(String key) {
        BSTNode cur = root, cand = null;
        while (cur != null) {
            if (cur.key.compareTo(key) < 0) {
                cand = cur;
                cur = cur.right;
            } else {
                cur = cur.left;
            }
        }
        return cand;
    }

    // SUCCESSOR: kunci terkecil yang lebih besar dari key
    public BSTNode successor(String key) {
        BSTNode cur = root, cand = null;
        while (cur != null) {
            if (cur.key.compareTo(key) > 0) {
                cand = cur;
                cur = cur.left;
            } else {
                cur = cur.right;
            }
        }
        return cand;
    }
}
