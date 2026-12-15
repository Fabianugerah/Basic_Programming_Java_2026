public class PengunjungCafe14 {

    static void daftarPengunjung(String... namaPengunjung) {
        System.out.println("Daftar Nama Pengunjung:");

        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }

        System.out.println("Jumlah pengunjung: " + namaPengunjung.length);
    }

    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("\nNomor meja: " + nomorMeja);
        System.out.println("Daftar pengunjung:");

        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    static int hitungTotalBelanja(int... harga) {
        int total = 0;

        for (int nilai : harga) {
            total += nilai;
        }

        return total;
    }

    public static void main(String[] args) {
        daftarPengunjung("Ali", "Budi", "Citra");
        daftarPengunjung("Andi");
        daftarPengunjung("Doni", "Eti", "Fahmi", "Galih");
        daftarPengunjung();

        String[] tamu = {"Ali", "Budi", "Citra"};
        daftarPengunjung(tamu);

        daftarPengunjung(5, "Ali", "Budi", "Citra");

        System.out.println("\nTotal belanja 1 item: " + hitungTotalBelanja(15000));
        System.out.println("Total belanja 3 item: " + hitungTotalBelanja(15000, 10000, 12000));
        System.out.println("Total belanja 5 item: "
                + hitungTotalBelanja(15000, 10000, 12000, 8000, 20000));
    }
}