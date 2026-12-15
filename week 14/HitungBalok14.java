import java.util.Scanner;

public class HitungBalok14 {

    static int hitungLuas(int pjg, int lb) {
        int luas = pjg * lb;
        return luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        return 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan panjang: ");
        int p = input.nextInt();

        System.out.print("Masukkan lebar: ");
        int l = input.nextInt();

        System.out.print("Masukkan tinggi: ");
        int t = input.nextInt();

        int luas = hitungLuas(p, l);
        int volume = hitungVolume(t, p, l);
        int luasPermukaan = hitungLuasPermukaanBalok(p, l, t);

        System.out.println("Luas persegi panjang adalah " + luas);
        System.out.println("Volume balok adalah " + volume);
        System.out.println("Luas permukaan balok adalah " + luasPermukaan);

        System.out.println("\nPengujian 3 ukuran balok:");
        int[][] data = {
            {4, 3, 5},
            {6, 2, 4},
            {7, 3, 2}
        };

        for (int i = 0; i < data.length; i++) {
            int panjang = data[i][0];
            int lebar = data[i][1];
            int tinggi = data[i][2];

            System.out.println("Balok " + (i + 1));
            System.out.println("Luas alas: " + hitungLuas(panjang, lebar));
            System.out.println("Volume: " + hitungVolume(tinggi, panjang, lebar));
            System.out.println("Luas permukaan: "
                    + hitungLuasPermukaanBalok(panjang, lebar, tinggi));
        }

        input.close();
    }
}