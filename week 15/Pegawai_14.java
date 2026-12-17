import java.util.Scanner;

public class Pegawai_14 {

    public static int cariJamTerbanyak(int[] jamKerja) {
        int maks = jamKerja[0];
        for (int i = 1; i < jamKerja.length; i++) {
            if (jamKerja[i] > maks) {
                maks = jamKerja[i];
            }
        }
        return maks;
    }

    public static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah pegawai: ");
        int jumlahPegawai = sc.nextInt();
        sc.nextLine();

        if (jumlahPegawai < 1) {
            System.out.println("Jumlah pegawai minimal 1.");
            sc.close();
            return;
        }

        String[] nama = new String[jumlahPegawai];
        int[][] jam = new int[jumlahPegawai][5];

        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.println("--- Pegawai ke-" + (i + 1) + " ---");
            System.out.print("Nama: ");
            nama[i] = sc.nextLine();

            for (int j = 0; j < 5; j++) {
                int nilai;
                do {
                    System.out.print("Jam kerja hari " + (j + 1) + ": ");
                    nilai = sc.nextInt();
                    if (nilai < 0 || nilai > 12) {
                        System.out.println("Jam tidak valid, ulangi!");
                    }
                } while (nilai < 0 || nilai > 12);
                jam[i][j] = nilai;
            }
            sc.nextLine();
        }

        System.out.println("\n===== REKAP PER PEGAWAI =====");
        int[] totalPerHari = new int[5];

        for (int i = 0; i < jumlahPegawai; i++) {
            int totalJam = 0;
            for (int j = 0; j < 5; j++) {
                totalJam += jam[i][j];
                totalPerHari[j] += jam[i][j];
            }

            int terbanyak = cariJamTerbanyak(jam[i]);
            String status = tentukanStatusLembur(totalJam);

            System.out.println("Nama                : " + nama[i]);
            System.out.println("Total jam kerja     : " + totalJam);
            System.out.println("Jam terbanyak/hari  : " + terbanyak);
            System.out.println("Status              : " + status);
            System.out.println("------------------------------");
        }

        System.out.println("===== TOTAL JAM KERJA PER HARI =====");
        int hariTertinggi = 0;
        for (int j = 0; j < 5; j++) {
            System.out.println("Hari " + (j + 1) + ": " + totalPerHari[j]);
            if (totalPerHari[j] > totalPerHari[hariTertinggi]) {
                hariTertinggi = j;
            }
        }
        System.out.println("Hari dengan total jam tertinggi: Hari " + (hariTertinggi + 1)
                + " (" + totalPerHari[hariTertinggi] + " jam)");

        sc.close();
    }
}