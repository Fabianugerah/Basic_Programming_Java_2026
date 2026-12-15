import java.util.Scanner;

public class RekapLaundry14 {

    static final String[] HARI = {
        "Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"
    };

    static String[] layanan = {
        "Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"
    };

    static int[] harga = {6000, 8000, 5000, 12000};

    static int[][] inputData(Scanner input) {
        int[][] data = {
            {12, 15, 10, 18, 20, 25},
            {20, 18, 22, 15, 30, 35},
            {8, 5, 10, 7, 6, 12},
            {3, 6, 2, 5, 8, 10}
        };

        return data;
    }

    static void tampilTabel(int[][] data) {
        System.out.printf("%-18s %10s", "Layanan", "Harga/kg");

        for (String hari : HARI) {
            System.out.printf("%10s", hari);
        }
        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-18s Rp%8d", layanan[i], harga[i]);

            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%10d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;

        for (int berat : data[idxLayanan]) {
            total += berat;
        }

        return total;
    }

    static void layananTerberat(int[][] data) {
        int indeksTerbesar = 0;

        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, indeksTerbesar)) {
                indeksTerbesar = i;
            }
        }

        System.out.println("Layanan dengan total berat tertinggi: "
                + layanan[indeksTerbesar] + " ("
                + totalPerLayanan(data, indeksTerbesar) + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int indeksHari = 0;
        int totalTerbesar = 0;

        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;

            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }

            if (totalHari > totalTerbesar) {
                totalTerbesar = totalHari;
                indeksHari = j;
            }
        }

        return indeksHari;
    }

    static void tampilPendapatan(int[][] data) {
        int totalPendapatan = 0;

        System.out.println("\n===== PENDAPATAN LAUNDRY =====");

        for (int i = 0; i < data.length; i++) {
            int totalBerat = totalPerLayanan(data, i);
            int pendapatan = totalBerat * harga[i];
            totalPendapatan += pendapatan;

            System.out.printf("%-18s %4d kg x Rp%,d = Rp%,d%n",
                    layanan[i], totalBerat, harga[i], pendapatan);
        }

        System.out.printf("Total pendapatan: Rp%,d%n", totalPendapatan);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[][] data = inputData(input);

        System.out.println("===== REKAP BERAT CUCIAN =====");
        tampilTabel(data);

        System.out.println("\n===== TOTAL PER LAYANAN =====");
        for (int i = 0; i < data.length; i++) {
            System.out.println(layanan[i] + ": "
                    + totalPerLayanan(data, i) + " kg");
        }

        layananTerberat(data);

        int hari = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + HARI[hari]);

        tampilPendapatan(data);

        input.close();
    }
}