import java.util.Scanner;

public class BankSampah14 {

    static double[] inputSetoran(int n, Scanner input) {
        double[] setoran = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = input.nextDouble();
        }

        return setoran;
    }

    static void tampilSetoran(double[] setoran) {
        System.out.println("\n===== DATA SETORAN NASABAH =====");

        for (int i = 0; i < setoran.length; i++) {
            System.out.printf("Nasabah ke-%d: %.2f kg%n", i + 1, setoran[i]);
        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;

        for (double berat : setoran) {
            total += berat;
        }

        return total;
    }

    static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
    }

    static int nasabahTerbanyak(double[] setoran) {
        int indeksTerbesar = 0;

        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[indeksTerbesar]) {
                indeksTerbesar = i;
            }
        }

        return indeksTerbesar;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final double HARGA_PER_KG = 3000;

        System.out.print("Masukkan jumlah nasabah: ");
        int n = input.nextInt();

        if (n <= 0) {
            System.out.println("Jumlah nasabah harus lebih dari 0.");
            input.close();
            return;
        }

        double[] setoran = inputSetoran(n, input);

        tampilSetoran(setoran);

        System.out.printf("%nTotal seluruh setoran: %.2f kg%n",
                totalSetoran(setoran));

        System.out.println("\n===== SALDO NASABAH =====");
        for (int i = 0; i < setoran.length; i++) {
            double saldo = hitungSaldo(setoran[i], HARGA_PER_KG);
            System.out.printf("Nasabah ke-%d: Rp %,.0f%n", i + 1, saldo);
        }

        int indeksTerbesar = nasabahTerbanyak(setoran);
        System.out.println("\nNasabah dengan setoran terbesar: Nasabah ke-"
                + (indeksTerbesar + 1));
        System.out.printf("Berat setoran: %.2f kg%n", setoran[indeksTerbesar]);

        input.close();
    }
}