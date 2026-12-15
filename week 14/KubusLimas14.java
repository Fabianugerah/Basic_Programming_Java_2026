import java.util.Scanner;

public class KubusLimas14 {

    static int luasPersegi(int s) {
        return s * s;
    }

    static int volumeKubus(int s) {
        return s * s * s;
    }

    static int luasPermukaanKubus(int s) {
        return 6 * luasPersegi(s);
    }

    static double volumeLimasPersegi(int s, int t) {
        return (double) luasPersegi(s) * t / 3;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n===== MENU BANGUN RUANG =====");
            System.out.println("1. Luas persegi");
            System.out.println("2. Volume kubus");
            System.out.println("3. Luas permukaan kubus");
            System.out.println("4. Volume limas persegi");
            System.out.println("0. Keluar");
            System.out.print("Pilih perhitungan: ");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan sisi persegi: ");
                    int sisiPersegi = input.nextInt();
                    System.out.println("Luas persegi: " + luasPersegi(sisiPersegi));
                    break;

                case 2:
                    System.out.print("Masukkan sisi kubus: ");
                    int sisiKubus = input.nextInt();
                    System.out.println("Volume kubus: " + volumeKubus(sisiKubus));
                    break;

                case 3:
                    System.out.print("Masukkan sisi kubus: ");
                    int sisiPermukaan = input.nextInt();
                    System.out.println("Luas permukaan kubus: "
                            + luasPermukaanKubus(sisiPermukaan));
                    break;

                case 4:
                    System.out.print("Masukkan sisi alas limas: ");
                    int sisiAlas = input.nextInt();
                    System.out.print("Masukkan tinggi limas: ");
                    int tinggi = input.nextInt();
                    System.out.println("Volume limas persegi: "
                            + volumeLimasPersegi(sisiAlas, tinggi));
                    break;

                case 0:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia.");
            }
        } while (pilihan != 0);

        input.close();
    }
}