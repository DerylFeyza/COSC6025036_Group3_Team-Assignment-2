// Mata Kuliah : COSC6025036 - Data Structures and Algorithm Analysis
// Tugas       : Team Assignment 2
// Kelas       : TEHA

// Group 3:
// 1. Muhammad Deryl Feyza        - 2902869771
// 2. Adinda Maria Viorina Patta  - 2902863175
// 3. Reva Berliani Nisa          - 2902839573
// 4. Ericedward Damanik          - 3002975670
import java.util.Scanner;

// Class Lagu merepresentasikan satu objek lagu dalam playlist dengan menerapkan enkapsulasi
class Lagu {

    private String judul;
    private String artis;
    private double durasi;

    // Constructor untuk menginisialisasi atribut judul, artis, dan durasi lagu
    public Lagu(String judul, String artis, double durasi) {
        this.judul = judul;
        this.artis = artis;
        this.durasi = durasi;
    }

    // Getter dan Setter (Enkapsulasi)
    // Mengembalikan judul lagu
    public String getJudul() {
        return judul;
    }

    // Mengubah judul lagu
    public void setJudul(String judul) {
        this.judul = judul;
    }

    // Mengembalikan nama artis lagu
    public String getArtis() {
        return artis;
    }

    // Mengubah nama artis lagu
    public void setArtis(String artis) {
        this.artis = artis;
    }

    // Mengembalikan durasi lagu (menit)
    public double getDurasi() {
        return durasi;
    }

    // Mengubah durasi lagu dan validasi harus bernilai lebih dari 0
    public void setDurasi(double durasi) {
        if (durasi > 0) {
            this.durasi = durasi;
        }
    }

    // Menampilkan informasi lagu dalam satu baris
    public void tampilkanInfo() {
        System.out.printf("%s - %s (%.2f menit)%n", judul, artis, durasi);
    }
}

public class PlaylistArray {

    private static final int KAPASITAS = 10;

    private Lagu[] playlist = new Lagu[KAPASITAS]; // array statis dengan nilai KAPASITAS 10
    private int jumlahLagu = 0;                    // data terisi di indeks 0 sampai jumlahLagu - 1
    private Scanner input = new Scanner(System.in); // baca input dengan input.nextLine()

    // Data awal agar setiap operasi bisa langsung diuji
    public PlaylistArray() {
        playlist[jumlahLagu++] = new Lagu("Rayuan Perempuan Gila", "Nadin Amizah", 5.20);
        playlist[jumlahLagu++] = new Lagu("Rumah Ke Rumah", "Hindia", 4.37);
        playlist[jumlahLagu++] = new Lagu("Monokrom", "Tulus", 3.34);
    }

    // Deryl: Traversal
    // Method untuk menampilkan semua lagu dengan cara perulangan memanggil method tampilkanInfo sesuai dengan jumlah elemen dalam array playlist yang disimpan di variable jumlah
    public void tampilkanSemuaLagu() {
        // Validasi menampilkan informasi "Playlist Kosong" jika jumlahLagu = 0
        if (jumlahLagu == 0) {
            System.out.println("Playlist masih kosong.");
            return;
        }

        for (int i = 0; i < jumlahLagu; i++) {
            System.out.print((i + 1) + ". ");
            playlist[i].tampilkanInfo();
        }
    }

    // Ericedward: Insertion
    // Method untuk menambah lagu baru ke posisi akhir array playlist
    public void tambahLagu() {
        if (jumlahLagu >= KAPASITAS) {
            System.out.println("Playlist sudah penuh (maksimal " + KAPASITAS + " lagu).");
            return;
        }

        System.out.print("Masukkan judul lagu : ");
        String judul = input.nextLine().trim();
        if (judul.isEmpty()) {
            System.out.println("Judul lagu tidak boleh kosong.");
            return;
        }

        System.out.print("Masukkan artis      : ");
        String artis = input.nextLine().trim();
        if (artis.isEmpty()) {
            System.out.println("Nama artis tidak boleh kosong.");
            return;
        }

        System.out.print("Masukkan durasi (menit): ");
        double durasi;
        try {
            durasi = Double.parseDouble(input.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Durasi harus berupa angka.");
            return;
        }

        if (durasi <= 0) {
            System.out.println("Durasi harus lebih dari 0.");
            return;
        }

        playlist[jumlahLagu] = new Lagu(judul, artis, durasi);
        jumlahLagu++;

        System.out.println("Lagu berhasil ditambahkan!");
        System.out.println();
        System.out.println("Daftar lagu saat ini:");
        tampilkanSemuaLagu();
    }

    // Ericedward: Deletion
    // Method untuk menghapus lagu berdasarkan judul dan menggeser elemen setelahnya ke kiri
    public void hapusLagu() {
        if (jumlahLagu == 0) {
            System.out.println("Playlist masih kosong.");
            return;
        }

        System.out.print("Masukkan judul lagu yang ingin dihapus: ");
        String judulCari = input.nextLine().trim();

        int indeksHapus = -1;
        for (int i = 0; i < jumlahLagu; i++) {
            if (playlist[i].getJudul().equalsIgnoreCase(judulCari)) {
                indeksHapus = i;
                break;
            }
        }

        if (indeksHapus == -1) {
            System.out.println("Lagu dengan judul \"" + judulCari + "\" tidak ditemukan.");
            return;
        }

        String judulTerhapus = playlist[indeksHapus].getJudul();

        // Geser elemen setelah indeks yang dihapus ke kiri agar data tetap rapat
        for (int i = indeksHapus; i < jumlahLagu - 1; i++) {
            playlist[i] = playlist[i + 1];
        }

        playlist[jumlahLagu - 1] = null;
        jumlahLagu--;

        System.out.println("Lagu \"" + judulTerhapus + "\" berhasil dihapus.");
    }

    // Adinda: Searching
    // Method untuk mencari lagu berdasarkan judul dengan linear search
    public void cariLagu() {
        if (jumlahLagu == 0) {
            System.out.println("Playlist masih kosong.");
            return;
        }

        System.out.print("Masukkan judul lagu yang dicari: ");
        String judulCari = input.nextLine().trim();

        // Linear search
        int indeksDitemukan = -1;
        for (int i = 0; i < jumlahLagu; i++) {
            // equalsIgnoreCase digunakan agar pencarian tidak sensitif terhadap huruf kapital
            if (playlist[i].getJudul().equalsIgnoreCase(judulCari)) {
                indeksDitemukan = i;
                break;
            }
        }

        // Jika masih -1, berarti semua elemen sudah dicek dan tidak ada yang cocok
        if (indeksDitemukan == -1) {
            System.out.println("Lagu dengan judul \"" + judulCari + "\" tidak ditemukan.");
        } else {
            System.out.println("Lagu ditemukan pada urutan ke-" + (indeksDitemukan + 1) + ":");
            System.out.print((indeksDitemukan + 1) + ". ");
            playlist[indeksDitemukan].tampilkanInfo();
        }
    }

    // Reva: Sorting
    // Method untuk mengurutkan lagu berdasarkan durasi (ascending) dengan Bubble Sort
    public void urutkanLaguBerdasarkanDurasi() {

        // Mengecek apakah playlist kosong
        if (jumlahLagu == 0) {
            System.out.println("Playlist masih kosong.");
            return;
        }

        // Menampilkan daftar lagu sebelum diurutkan
        System.out.println("\n=== DAFTAR LAGU SEBELUM DIURUTKAN ===");
        tampilkanSemuaLagu();

        // Proses pengurutan menggunakan Bubble Sort
        for (int i = 0; i < jumlahLagu - 1; i++) {
            for (int j = 0; j < jumlahLagu - i - 1; j++) {

                if (playlist[j].getDurasi()
                        > playlist[j + 1].getDurasi()) {

                    // Menukar posisi lagu
                    Lagu sementara = playlist[j];
                    playlist[j] = playlist[j + 1];
                    playlist[j + 1] = sementara;
                }
            }
        }

        // Menampilkan daftar lagu setelah diurutkan
        System.out.println("\n=== DAFTAR LAGU SETELAH DIURUTKAN ===");
        tampilkanSemuaLagu();
    }

    // Perulangan do while yang terus berulang selama user tidak memilih opsi keluar dan switch case untuk pemilihanmenu yang interaktif
    public static void main(String[] args) {
        PlaylistArray app = new PlaylistArray();
        String pilihan;

        do {
            System.out.println();
            System.out.println("=== MENU PLAYLIST MUSIK ===");
            System.out.println("1. Tampilkan semua lagu");
            System.out.println("2. Tambah lagu baru");
            System.out.println("3. Hapus lagu berdasarkan judul");
            System.out.println("4. Cari lagu berdasarkan judul");
            System.out.println("5. Urutkan berdasarkan durasi");
            System.out.println("6. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = app.input.nextLine().trim();

            switch (pilihan) {
                case "1":
                    System.out.println("Daftar lagu saat ini:");
                    app.tampilkanSemuaLagu();
                    break;
                case "2":
                    app.tambahLagu();
                    break;
                case "3":
                    app.hapusLagu();
                    break;
                case "4":
                    app.cariLagu();
                    break;
                case "5":
                    app.urutkanLaguBerdasarkanDurasi();
                    break;
                case "6":
                    System.out.println("Terima kasih, program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Masukkan angka 1-6.");
            }
        } while (!pilihan.equals("6"));
    }
}
