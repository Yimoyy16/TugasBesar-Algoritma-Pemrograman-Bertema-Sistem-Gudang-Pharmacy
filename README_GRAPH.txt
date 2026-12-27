PHARMACY INVENTORY - PENAMBAHAN GRAPH

File baru:
- Graph.java: implementasi Graph tidak berarah menggunakan Adjacency List, BFS, DFS, dan Shortest Path (BFS).

File yang diubah:
- PharmacyInventory.java: menambahkan inisialisasi jaringan lokasi dan menu nomor 8.

Cara menjalankan (dari folder PharmacyInventory):
1. javac *.java
2. java PharmacyInventory
3. Pilih menu 8 untuk fitur Graph.

ID lokasi yang digunakan:
PENERIMAAN, GUDANG_UTAMA, RAK_ANALGESIK, RAK_ANTIBIOTIK,
RAK_SUPLEMEN, RAK_ALKES, PENGEMASAN.

Fitur Graph:
1. Menampilkan Adjacency List (hubungan lokasi).
2. BFS: menelusuri lokasi melebar dari lokasi awal.
3. DFS: menelusuri lokasi secara mendalam dari lokasi awal.
4. Shortest Path: mencari jalur dengan jumlah edge paling sedikit menggunakan BFS.

Catatan akademik:
Jaringan lokasi dan koneksinya adalah simulasi untuk demonstrasi Graph, bukan denah gudang nyata.
Shortest Path mengoptimalkan jumlah perpindahan (edge), bukan jarak meter atau waktu tempuh.
Graph ini memodelkan jalur lokasi; data obat belum memiliki atribut rak/lokasi individual.
