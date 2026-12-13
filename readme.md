# Jobdesk Team Assignment 2

**Mata Kuliah:** COSC6025036 — Data Structures and Algorithm Analysis  
**Tugas:** R1/TK2 — Arrays and its Operations  
**Soal:** [`R1_TK2 - COSC6025 - Data Structures and Algorithm Analysis.doc`](<R1_TK2 - COSC6025 - Data Structures and Algorithm Analysis.doc>)

## Soal

1. **Operasi Array: Traversal, Searching, Insertion, Deletion (40%)**
   - Menu interaktif: tampilkan semua lagu, tambah lagu baru, hapus lagu berdasarkan judul, cari lagu berdasarkan judul, keluar.
   - Array statis dengan ukuran maksimum 10.
   - Saat menambah lagu, periksa apakah playlist sudah penuh.
   - Saat menghapus lagu, geser elemen array agar data tetap rapat.
   - Pencarian menggunakan linear search.
2. **Analisis Kompleksitas Operasi (30%)**
   - Jelaskan kompleksitas waktu (Big O) Traversal, Searching, Insertion, dan Deletion di laporan.
3. **Sorting Berdasarkan Durasi (20%)**
   - Urutkan lagu secara ascending dengan Bubble Sort atau Selection Sort.
   - Tampilkan hasil sebelum dan sesudah pengurutan.
   - Jelaskan di laporan mengapa algoritma tersebut O(n²).
4. **Kerapian Program dan Dokumentasi (10%)**
   - Kode rapi dengan indentasi konsisten, setiap fungsi utama berkomentar, output jelas dan mudah dibaca.

## Pembagian Tugas

| Nama | NIM | Kode (`PlaylistArray.java`) | Penjelasan untuk laporan | Perkiraan bobot |
| - | - | - | - | :-: |
| Muhammad Deryl Feyza | `2902869771` | Menu interaktif, Traversal | Kompleksitas Traversal | ±26% |
| Ericedward Damanik | `3002975670` | Insertion, Deletion | Kompleksitas Insertion | ±26% |
| Reva Berliani Nisa | `2902839573` | Sorting | Mengapa algoritma sorting O(n²) | ±22% |
| Adinda Maria Viorina Patta | `2902863175` | Searching | Kompleksitas Searching dan Deletion | ±26% |

Soal 4 berlaku untuk semua: setiap orang merapikan dan memberi komentar pada bagiannya sendiri.

### Muhammad Deryl Feyza

- `main`: menu berulang sampai pengguna memilih keluar, dan tangani pilihan yang tidak valid.
- Menu mengikuti contoh output: 1. Tampilkan, 2. Tambah, 3. Hapus, 4. Cari, 5. Urutkan, 6. Keluar.
- `tampilkanSemuaLagu()`: tampilkan nomor dan `tampilkanInfo()` tiap lagu; tangani playlist kosong.
- Baris Traversal pada tabel kompleksitas.

**Dependensi:** tidak ada.

### Ericedward Damanik

- `tambahLagu()`: cek playlist penuh, minta judul, artis, durasi, simpan di `playlist[jumlahLagu]`, lalu tampilkan daftar lagu.
- `hapusLagu()`: cari berdasarkan judul, geser elemen setelahnya ke kiri, kosongkan slot terakhir, kurangi `jumlahLagu`; tangani judul yang tidak ditemukan.
- Baris Insertion pada tabel kompleksitas.

**Dependensi:** Deryl, karena `tambahLagu()` menampilkan daftar lagu lewat `tampilkanSemuaLagu()`.

### Reva Berliani Nisa

- `urutkanLaguBerdasarkanDurasi()`: pilih Bubble Sort atau Selection Sort, urutkan ascending, tampilkan sebelum dan sesudah.
- Penjelasan singkat mengapa algoritma tersebut O(n²).

**Dependensi:** Deryl, karena hasil sebelum dan sesudah pengurutan ditampilkan lewat `tampilkanSemuaLagu()`.

### Adinda Maria Viorina Patta

- `cariLagu()`: minta judul, lakukan linear search, tampilkan lagu jika ditemukan atau pesan jika tidak.
- Baris Searching dan Deletion pada tabel kompleksitas. Deletion = mencari judul (linear search) lalu menggeser elemen, jadi tidak perlu menunggu kode Ericedward.

**Dependensi:** tidak ada.

## Lanjutan dari Team Assignment 1

Tugas ini mengembangkan `PlaylistOOP.java` dari TK1. Class `Lagu` dan lagu contohnya dipakai kembali (`tampilkanInfo()` diubah menjadi satu baris sesuai contoh output). `User`, `Admin`, dan `Member` tidak dibawa karena struktur yang diminta TK2 hanya `Lagu` dan `PlaylistArray`.

Logika TK1 berikut bisa diadaptasi (di TK2 array dan `jumlahLagu` sudah menjadi atribut class, jadi tidak perlu dikirim sebagai parameter):

| Bagian TK2 | Referensi di `PlaylistOOP.java` | Pengerja |
| - | - | - |
| Menu interaktif | `main` (loop, `switch`, validasi pilihan) | Deryl |
| Traversal | `Admin.lihatDaftarLagu` | Deryl |
| Insertion | `Admin.tambahLagu` dan `case 2` di `main` (input dan validasi durasi) | Ericedward |
| Searching | `Member.lihatDetailLagu` | Adinda |
| Deletion | Belum ada, dibuat baru | Ericedward |
| Sorting | Belum ada, dibuat baru | Reva |

## Tabel Kompleksitas

| Operasi | Kompleksitas | Penjelasan | Diisi oleh |
| - | - | - | - |
| Traversal | | | Deryl |
| Searching | `O(n)` | Searching memakai linear search di `cariLagu()` : perulangan `for` menelusuri array dari indeks 0 sampai `jumlahLagu - 1` dan membandingkan judul tiap lagu dengan judul yang dicari (`equalsIgnoreCase`), lalu berhenti (`break`) begitu ketemu. Satu perbandingan bernilai O(1). Best case O(1) jika lagu ada di index pertama. Worst case O(n) jika lagu ada di index terakhir atau tidak ditemukan. Big O, kompleksitasnya O(n). | Adinda |
| Insertion | `O(1)` | Lagu baru langsung ditambahkan ke indeks akhir yang kosong (`playlist[jumlahLagu]`) tanpa menggeser elemen lain, sehingga waktu eksekusinya konstan dan tidak bergantung pada jumlah lagu. | Ericedward |
| Deletion | `O(n)` | Deletion di `hapusLagu()` terdiri dari dua tahap. Pertama, mencari lagu berdasarkan judul dengan linear search, paling banyak n perbandingan, yaitu O(n). Kedua, menggeser semua elemen setelah lagu yang dihapus satu posisi ke kiri agar array tetap rapat, paling banyak n - 1 pergeseran, yaitu O(n). Total O(n) + O(n) = O(2n), dan konstanta 2 dihilangkan sehingga menjadi O(n). Worst case terjadi saat menghapus lagu di indeks 0 karena semua elemen sesudahnya harus digeser. Berbeda dengan Insertion di akhir array yang O(1), Deletion lebih mahal karena harus menggeser elemen. | Adinda |

**Sorting O(n²)** (diisi Reva):

## Catatan

- Baca input hanya dengan `input.nextLine()` (angka: `Double.parseDouble(...)`). Jika dicampur dengan `nextInt()` atau `nextDouble()`, program bisa melewati pertanyaan berikutnya.
