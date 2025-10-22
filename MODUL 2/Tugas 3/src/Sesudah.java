import java.text.DecimalFormat;
import java.util.Scanner;

// --- Class Barang (memisahkan data barang) ---
class Barang {
    private String nama;
    private int harga;
    private int jumlah;

    public Barang(String nama, int harga, int jumlah) {
        this.nama = nama;
        this.harga = harga;
        this.jumlah = jumlah;
    }

    public int getSubtotal() {
        return harga * jumlah;
    }

    public String getNama() {
        return nama;
    }
}

// --- Class utama ---
public class Sesudah {
    private static final DecimalFormat formatRupiah = new DecimalFormat("#,###");

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Program Hitung Total Belanja Online ===");
        int jumlahBarang = inputAngka(input, "Masukkan jumlah barang: ");

        Barang[] daftarBarang = new Barang[jumlahBarang];

        for (int i = 0; i < jumlahBarang; i++) {
            System.out.println("\nBarang ke-" + (i + 1));
            System.out.print("Nama Barang: ");
            String nama = input.nextLine();

            int harga = inputAngka(input, "Harga Barang: ");
            int jumlah = inputAngka(input, "Jumlah Beli: ");

            daftarBarang[i] = new Barang(nama, harga, jumlah);
        }

        int total = hitungTotal(daftarBarang);
        double diskon = hitungDiskon(total);
        double totalBayar = total - diskon;

        tampilkanStruk(total, diskon, totalBayar);
    }

    // --- Metode tambahan (Refactoring 1: Extract Method) ---
    private static int inputAngka(Scanner input, String pesan) {
        int nilai = 0;
        boolean valid = false;
        while (!valid) {
            try {
                System.out.print(pesan);
                nilai = Integer.parseInt(input.nextLine());
                valid = true;
            } catch (NumberFormatException e) {
                System.out.println("Input tidak valid! Harus angka.");
            }
        }
        return nilai;
    }

    // --- Metode tambahan (Refactoring 2: Extract Method) ---
    private static int hitungTotal(Barang[] daftar) {
        int total = 0;
        for (Barang b : daftar) {
            total += b.getSubtotal();
        }
        return total;
    }

    // --- Metode tambahan (Refactoring 3: Extract Method) ---
    private static double hitungDiskon(int total) {
        if (total >= 500000) return total * 0.1;
        else if (total >= 300000) return total * 0.05;
        else return 0;
    }

    // --- Metode tambahan (Refactoring 4: Extract Method) ---
    private static void tampilkanStruk(double total, double diskon, double totalBayar) {
        System.out.println("\n=== Struk Belanja ===");
        System.out.println("Total Harga Barang : Rp" + formatRupiah.format(total));
        System.out.println("Diskon             : Rp" + formatRupiah.format(diskon));
        System.out.println("Total Bayar        : Rp" + formatRupiah.format(totalBayar));
    }
}
