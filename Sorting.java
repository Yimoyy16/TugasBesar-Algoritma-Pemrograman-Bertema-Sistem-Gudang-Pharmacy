import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Algoritma sorting yang dibuat sendiri: Bubble Sort dan Merge Sort.
 * Tidak menggunakan fungsi sorting bawaan Java.
 */
public class Sorting {

    // Konstanta field untuk menentukan kunci pengurutan
    public static final int F_NAMA = 1, F_HARGA = 2, F_ED = 3, F_STOK = 4, F_KODE = 5;

    // Membandingkan dua obat berdasarkan field yang dipilih
    public static int compareBy(Obat a, Obat b, int field) {
        switch (field) {
            case F_NAMA:  return a.nama.compareToIgnoreCase(b.nama);
            case F_HARGA: return Integer.compare(a.harga, b.harga);
            case F_ED:    return a.kedaluwarsa.compareTo(b.kedaluwarsa);
            case F_KODE:  return a.kode.compareTo(b.kode);
            default:      return Integer.compare(a.stok, b.stok);
        }
    }

    // BUBBLE SORT: mengurutkan list secara in-place
    public static void bubbleSort(List<Obat> arr, int field) {
        int n = arr.size();
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (compareBy(arr.get(j), arr.get(j + 1), field) > 0) {
                    Collections.swap(arr, j, j + 1);
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }

    // MERGE SORT: mengembalikan list baru yang sudah terurut
    public static List<Obat> mergeSort(List<Obat> list, int field) {
        if (list.size() <= 1) return new ArrayList<>(list);
        int mid = list.size() / 2;
        List<Obat> left = mergeSort(list.subList(0, mid), field);
        List<Obat> right = mergeSort(list.subList(mid, list.size()), field);

        List<Obat> hasil = new ArrayList<>();
        int i = 0, j = 0;
        while (i < left.size() && j < right.size()) {
            if (compareBy(left.get(i), right.get(j), field) <= 0) hasil.add(left.get(i++));
            else hasil.add(right.get(j++));
        }
        while (i < left.size()) hasil.add(left.get(i++));
        while (j < right.size()) hasil.add(right.get(j++));
        return hasil;
    }
}
