import java.util.Scanner;

public class RekapLaundryDinamis14 {

    static int[][] inputData(Scanner input, String[] layanan, int[] harga,
            int jumlahLayanan, int jumlahHari) {

        int[][] data = new int[jumlahLayanan][jumlahHari];

        for (int i = 0; i < jumlahLayanan; i++) {
            System.out.println("\nLayanan ke-" + (i + 1) + ": " + layanan[i]);

            for (int j = 0; j < jumlahHari; j++) {
                System.out.print("Berat cucian Hari ke-" + (j + 1) + " (kg): ");
                data[i][j] = input.nextInt();
            }
        }

        return data;
    }

    static void tampilTabel(int[][] data, String[] layanan, int[] harga) {
        System.out.printf("%-18s %12s", "Layanan", "Harga/kg");

        for (int j = 0; j < data[0].length; j++) {
            System.out.printf("%12s", "Hari ke-" + (j + 1));
        }
        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-18s Rp%10d", layanan[i], harga[i]);

            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%12d", data[i][j]);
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

    static int hariTersibuk(int[][] data) {
        int indeksTerbesar = 0;
        int beratTerbesar = -1;

        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;

            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }

            if (totalHari > beratTerbesar) {
                beratTerbesar = totalHari;
                indeksTerbesar = j;
            }
        }

        return indeksTerbesar;
    }

    static void tampilRekap(int[][] data, String[] layanan, int[] harga) {
        int totalPendapatan = 0;
        int indeksLayananTerbesar = 0;

        System.out.println("\n===== TOTAL DAN PENDAPATAN =====");

        for (int i = 0; i < data.length; i++) {
            int totalBerat = totalPerLayanan(data, i);
            int pendapatan = totalBerat * harga[i];
            totalPendapatan += pendapatan;

            System.out.printf("%s: %d kg, pendapatan Rp%,d%n",
                    layanan[i], totalBerat, pendapatan);

            if (totalBerat > totalPerLayanan(data, indeksLayananTerbesar)) {
                indeksLayananTerbesar = i;
            }
        }

        System.out.println("Layanan dengan total berat tertinggi: "
                + layanan[indeksLayananTerbesar] + " ("
                + totalPerLayanan(data, indeksLayananTerbesar) + " kg)");

        int hari = hariTersibuk(data);
        System.out.println("Hari tersibuk: Hari ke-" + (hari + 1));

        System.out.printf("Total pendapatan: Rp%,d%n", totalPendapatan);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah layanan: ");
        int jumlahLayanan = input.nextInt();

        System.out.print("Masukkan jumlah hari: ");
        int jumlahHari = input.nextInt();
        input.nextLine();

        if (jumlahLayanan <= 0 || jumlahHari <= 0) {
            System.out.println("Jumlah layanan dan hari harus lebih dari 0.");
            input.close();
            return;
        }

        String[] layanan = new String[jumlahLayanan];
        int[] harga = new int[jumlahLayanan];

        for (int i = 0; i < jumlahLayanan; i++) {
            System.out.print("Masukkan nama layanan ke-" + (i + 1) + ": ");
            layanan[i] = input.nextLine();

            System.out.print("Masukkan harga per kg layanan tersebut: ");
            harga[i] = input.nextInt();
            input.nextLine();
        }

        int[][] data = inputData(input, layanan, harga,
                jumlahLayanan, jumlahHari);

        System.out.println("\n===== TABEL REKAP CUCIAN =====");
        tampilTabel(data, layanan, harga);

        tampilRekap(data, layanan, harga);

        input.close();
    }
}