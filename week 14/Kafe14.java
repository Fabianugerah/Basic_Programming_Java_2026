import java.util.Scanner;

public class Kafe14 {

    static String[] namaMenu = {
        "Kopi Hitam", "Cappuccino", "Latte",
        "Teh Tarik", "Roti Bakar", "Mie Goreng"
    };

    static int[] hargaMenu = {
        15000, 20000, 22000, 12000, 10000, 18000
    };

    public static void Menu() {
        System.out.println("\n====== MENU RESTO KAFE ======");
        for (int i = 0; i < namaMenu.length; i++) {
            System.out.printf("%d. %-15s Rp %,d%n", i + 1, namaMenu[i], hargaMenu[i]);
        }
        System.out.println("=============================");
    }

    public static int hitungTotalHargaNoAbsen(int pilihanMenu, int banyakItem) {
        if (pilihanMenu < 1 || pilihanMenu > hargaMenu.length || banyakItem <= 0) {
            return 0;
        }

        return hargaMenu[pilihanMenu - 1] * banyakItem;
    }

    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        double persentaseDiskon = 0;

        if (kodePromo.equalsIgnoreCase("DISKON50")) {
            persentaseDiskon += 0.50;
        } else if (kodePromo.equalsIgnoreCase("DISKON30")) {
            persentaseDiskon += 0.30;
        } else if (!kodePromo.equalsIgnoreCase("-")) {
            System.out.println("Kode promo invalid");
        }

        if (isMember) {
            persentaseDiskon += 0.10;
        }

        if (persentaseDiskon > 1.0) {
            persentaseDiskon = 1.0;
        }

        return (int) (total * persentaseDiskon);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Menu();

        System.out.print("Masukkan jumlah jenis menu yang dipesan: ");
        int jumlahPesanan = input.nextInt();

        int totalBayar = 0;

        for (int i = 0; i < jumlahPesanan; i++) {
            System.out.print("Masukkan nomor menu ke-" + (i + 1) + ": ");
            int pilihanMenu = input.nextInt();

            System.out.print("Masukkan banyak item: ");
            int banyakItem = input.nextInt();

            if (pilihanMenu < 1 || pilihanMenu > hargaMenu.length) {
                System.out.println("Menu tidak tersedia. Pesanan dilewati.");
                continue;
            }

            if (banyakItem <= 0) {
                System.out.println("Jumlah item harus lebih dari 0. Pesanan dilewati.");
                continue;
            }

            int subtotal = hitungTotalHargaNoAbsen(pilihanMenu, banyakItem);
            totalBayar += subtotal;

            System.out.printf("%s x %d = Rp %,d%n",
                    namaMenu[pilihanMenu - 1], banyakItem, subtotal);
        }

        input.nextLine();
        System.out.print("Masukkan kode promo (DISKON50/DISKON30/-): ");
        String kodePromo = input.nextLine();

        System.out.print("Apakah Anda member? (y/n): ");
        boolean isMember = input.nextLine().equalsIgnoreCase("y");

        int diskon = hitungDiskon(totalBayar, kodePromo, isMember);
        int totalAkhir = totalBayar - diskon;

        System.out.printf("%nTotal harga : Rp %,d%n", totalBayar);
        System.out.printf("Besar diskon: Rp %,d%n", diskon);
        System.out.printf("Total bayar : Rp %,d%n", totalAkhir);

        input.close();
    }
}