// Mata Kuliah : COSC6025036 - Data Structures and Algorithm Analysis
// Tugas       : Team Assignment 2
// Program     : sistem manajemen playlist musik dengan array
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

    private Lagu[] playlist = new Lagu[KAPASITAS]; // array statis
    private int jumlahLagu = 0;                    // data terisi di indeks 0 sampai jumlahLagu - 1
    private Scanner input = new Scanner(System.in); // baca input dengan input.nextLine()

    // Data awal agar setiap operasi bisa langsung diuji
    public PlaylistArray() {
        playlist[jumlahLagu++] = new Lagu("Cincin", "Hindia", 4.26);
        playlist[jumlahLagu++] = new Lagu("Nina", ".Feast", 4.38);
        playlist[jumlahLagu++] = new Lagu("Semua Aku Dirayakan", "Nadin Amizah", 5.11);
    }

    // TODO (Deryl): Traversal
    public void tampilkanSemuaLagu() {
    }

    // TODO (Ericedward): Insertion
    public void tambahLagu() {
    }

    // TODO (Ericedward): Deletion
    public void hapusLagu() {
    }

    // TODO (Adinda): Searching (linear search)
    public void cariLagu() {
    }

    // TODO (Reva): Sorting berdasarkan durasi (ascending)
    public void urutkanLaguBerdasarkanDurasi() {
    }

    // TODO (Deryl): menu interaktif
    public static void main(String[] args) {
    }
}
