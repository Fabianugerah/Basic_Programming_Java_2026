# JOBSHEET 12 - FUNGSI 1

**Identitas Mahasiswa:**

- **Nama:** Fabianugerah Bainasshiddiq
- **NIM:** 264107020026
- **Kelas / No. Presensi:** TI-1D / 14

---

## 1: TUJUAN PRAKTIKUM

1. Memahami penggunaan fungsi `static` pada Java dengan parameter dan nilai kembalian.
2. Membuat program menggunakan fungsi `static` dan mengeksekusinya.
3. Menggunakan parameter `varargs` serta membandingkan program yang menggunakan fungsi dan tanpa fungsi.

---

## 2: HASIL PERCOBAAN & ANALISIS

### 2.1 Percobaan 1: Membuat Fungsi Tanpa Parameter

Pada percobaan ini dibuat fungsi `Menu()` tanpa parameter untuk menampilkan daftar menu kafe. Fungsi dipanggil dari dalam `main()`.

#### 2.1.1 Kode Program Java

**Kafe14.java:**

```java
public class Kafe14 {

    public static void Menu() {
        System.out.println("====== MENU RESTO KAFE ======");
        System.out.println("1. Kopi Hitam - Rp 15.000");
        System.out.println("2. Cappuccino - Rp 20.000");
        System.out.println("3. Latte - Rp 22.000");
        System.out.println("4. Teh Tarik - Rp 12.000");
        System.out.println("5. Roti Bakar - Rp 10.000");
        System.out.println("6. Mie Goreng - Rp 18.000");
        System.out.println("=============================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }

    public static int jumlahMenu() {
        return 6;
    }

    public static void main(String[] args) {
        Menu();

        System.out.println("Jumlah menu tersedia: " + jumlahMenu());
    }
}
```

#### 2.1.2 Hasil Running / Screenshoot Output

Berikut adalah tampilan *output* setelah program dijalankan:

![Output Percobaan 1](assets/output_percobaan1.png)

#### 2.1.3 Jawaban Pertanyaan / Pertanyaan Refleksi

- **Pertanyaan 1:** Apakah fungsi tanpa parameter selalu harus bertipe `void`? Jelaskan, lalu berikan satu contoh fungsi tanpa parameter yang mengembalikan nilai dalam konteks program kafe.
  - **Jawab:** Tidak. Fungsi tanpa parameter tidak harus bertipe `void`. Fungsi tanpa parameter dapat menggunakan tipe data lain apabila perlu mengembalikan nilai. Contohnya `public static int jumlahMenu()` yang mengembalikan angka `6`. Fungsi `void` hanya menjalankan perintah tanpa mengembalikan nilai.

- **Pertanyaan 2:** Panggil fungsi `Menu()` sebanyak tiga kali di dalam `main()`. Bandingkan dengan menulis perintah menu langsung tiga kali tanpa fungsi.
  - **Jawab:** Jika menggunakan fungsi, cukup menulis `Menu();` sebanyak tiga baris. Jika tanpa fungsi, seluruh perintah `println` untuk daftar menu harus ditulis ulang sebanyak tiga kali. Pada contoh ini terdapat sekitar 9 baris perintah tampilan menu, sehingga tanpa fungsi diperlukan sekitar 27 baris perintah tampilan. Fungsi membuat kode lebih ringkas, mengurangi pengulangan, dan memudahkan perbaikan.

- **Pertanyaan 3:** Hapus kata kunci `static` pada fungsi `Menu()`. Apa yang terjadi?
  - **Jawab:** Jika `static` dihapus tetapi `Menu()` tetap dipanggil langsung dari `main()` yang bersifat static, compiler menampilkan error seperti `non-static method Menu() cannot be referenced from a static context`. Hal ini terjadi karena fungsi non-static harus dipanggil melalui objek, sedangkan `main()` tidak memiliki objek `Kafe14` secara otomatis. Solusinya membuat objek terlebih dahulu atau mempertahankan `static`.

- **Pertanyaan 4:** Pindahkan deklarasi `Menu()` ke bawah `main()`. Apakah hasil berubah?
  - **Jawab:** Hasil program tidak berubah. Java membaca deklarasi method sebagai bagian dari class, sehingga method dapat dipanggil meskipun penulisannya berada di bawah `main()`. Eksekusi dimulai dari `main()`, kemudian ketika menemukan `Menu()`, program menjalankan isi fungsi tersebut. Urutan penulisan method di dalam class tidak menentukan urutan pemanggilan.

---

### 2.2 Percobaan 2: Membuat Fungsi dengan Parameter

Fungsi `Menu()` dimodifikasi agar menerima nama pelanggan dan status member. Program juga menambahkan jam kunjung serta membaca data melalui `Scanner`.

#### 2.2.1 Kode Program Java

**Kafe14.java:**

```java
import java.util.Scanner;

public class Kafe14 {

    public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {
        System.out.println("\nSelamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }

        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman.");
        }

        System.out.println("====== MENU RESTO KAFE ======");
        System.out.println("1. Kopi Hitam - Rp 15.000");
        System.out.println("2. Cappuccino - Rp 20.000");
        System.out.println("3. Latte - Rp 22.000");
        System.out.println("4. Teh Tarik - Rp 12.000");
        System.out.println("5. Roti Bakar - Rp 10.000");
        System.out.println("6. Mie Goreng - Rp 18.000");
        System.out.println("=============================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama pelanggan: ");
        String nama = input.nextLine();

        System.out.print("Apakah pelanggan member? (y/n): ");
        String status = input.nextLine();

        boolean isMember = status.equalsIgnoreCase("y");

        System.out.print("Masukkan jam kunjung (0-23): ");
        int jam = input.nextInt();

        Menu(nama, isMember, jam);

        input.close();
    }
}
```

#### 2.2.2 Hasil Running / Screenshoot Output

Berikut adalah tampilan *output* setelah program dijalankan:

![Output Percobaan 2](assets/output_percobaan2.png)

#### 2.2.3 Jawaban Pertanyaan / Pertanyaan Refleksi

- **Pertanyaan 1:** Apa kegunaan parameter `namaPelanggan` dan `isMember`?
  - **Jawab:** Parameter digunakan untuk menerima data dari bagian program yang memanggil fungsi. `namaPelanggan` menerima nama yang akan ditampilkan pada sapaan, sedangkan `isMember` menerima nilai boolean untuk menentukan apakah pesan diskon member ditampilkan. Nilai argumen yang berbeda menghasilkan output yang berbeda.

- **Pertanyaan 2:** Jelaskan perbedaan parameter dan argumen.
  - **Jawab:** Parameter adalah variabel yang ditulis pada deklarasi fungsi, yaitu `String namaPelanggan` dan `boolean isMember` (serta `int jamKunjung` pada modifikasi). Argumen adalah nilai yang dikirim ketika fungsi dipanggil, misalnya `"Andi"`, `true`, dan `15` pada `Menu("Andi", true, 15)`.

- **Pertanyaan 3:** Apa yang terjadi pada pemanggilan `Menu()` dan `Menu(true, "Andi")`?
  - **Jawab:** `Menu()` menghasilkan error karena jumlah argumennya kurang, sedangkan fungsi membutuhkan parameter. `Menu(true, "Andi")` menghasilkan error karena urutan dan tipe argumennya tidak sesuai. Parameter pertama harus `String`, sedangkan parameter kedua harus `boolean`. Pada versi modifikasi tiga parameter, pemanggilan juga harus mengirimkan argumen ketiga bertipe `int`.

- **Pertanyaan 4:** Tambahkan parameter jam kunjung dan input menggunakan `Scanner`.
  - **Jawab:** Sudah diterapkan pada kode di atas. Kondisi `jamKunjung >= 14 && jamKunjung <= 16` memeriksa apakah pelanggan datang pada rentang pukul 14 sampai 16. Jika benar, program menampilkan pesan Happy Hour. Untuk Budi yang merupakan member dan datang pukul 15, kedua pesan diskon akan tampil.

- **Pertanyaan 5:** Mengapa perubahan variabel `nama` di dalam `ubahNama()` tidak mengubah variabel di `main()`?
  - **Jawab:** Karena Java mengirimkan nilai argumen ke parameter. Untuk objek `String`, nilai referensinya juga disalin dan `String` bersifat immutable (tidak dapat diubah). Penugasan `nama = "Tamu"` hanya mengubah variabel lokal di fungsi, bukan variabel `nama` milik `main()`.

  **Contoh:**

  ```java
  public class ContohUbahNama {
      public static void ubahNama(String nama) {
          nama = "Tamu";
          System.out.println("Di dalam fungsi: " + nama);
      }

      public static void main(String[] args) {
          String nama = "Andi";
          ubahNama(nama);
          System.out.println("Di main: " + nama);
      }
  }
  ```

  **Output:**

  ```text
  Di dalam fungsi: Tamu
  Di main: Andi
  ```

---

### 2.3 Percobaan 3: Membuat Fungsi dengan Nilai Kembalian

Pada percobaan ini dibuat fungsi untuk menghitung total harga berdasarkan nomor menu dan jumlah item. Program dikembangkan agar menerima beberapa jenis pesanan, memvalidasi nomor menu, dan menghitung diskon.

#### 2.3.1 Kode Program Java

**Kafe14.java:**

```java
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
```

#### 2.3.2 Hasil Running / Screenshoot Output

Berikut adalah tampilan *output* setelah program dijalankan:

![Output Percobaan 3](assets/output_percobaan3.png)

#### 2.3.3 Jawaban Pertanyaan / Pertanyaan Refleksi

- **Pertanyaan 1:** Sebutkan tipe data nilai kembalian dan parameter fungsi `hitungTotalHargaNoAbsen`.
  - **Jawab:** Nilai kembalian bertipe `int`, yaitu total harga pesanan. Parameter `int pilihanMenu` digunakan untuk menerima nomor menu, sedangkan `int banyakItem` digunakan untuk menerima jumlah porsi. Berbeda dengan `Menu()` yang bertipe `void`, fungsi perhitungan membutuhkan nilai kembalian agar hasilnya dapat digunakan kembali. Fungsi yang hanya menampilkan informasi tidak harus mengembalikan nilai.

- **Pertanyaan 2:** Apa yang terjadi jika fungsi dipanggil tanpa menyimpan nilai kembaliannya dan jika `return` dihapus?
  - **Jawab:**
    - Fungsi bertipe `int` boleh dipanggil tanpa menyimpan hasilnya. Program tetap dapat dikompilasi dan dijalankan, tetapi nilai hasil perhitungan tidak dimanfaatkan.
    - Jika `return hargaTotal;` dihapus dari fungsi bertipe `int`, compiler akan menghasilkan error karena fungsi harus mengembalikan nilai bertipe `int` pada setiap jalur eksekusi yang normal.

- **Pertanyaan 3:** Apa penyebab error saat memasukkan nomor menu 7 atau 0? Bagaimana menerima lebih dari satu menu dan menolak nomor yang tidak tersedia?
  - **Jawab:** Pada kode awal, nomor menu digunakan sebagai indeks array melalui `hargaItems[pilihanMenu - 1]`. Nomor 7 menghasilkan indeks 6 yang berada di luar array, sedangkan nomor 0 menghasilkan indeks -1. Keduanya dapat menyebabkan `ArrayIndexOutOfBoundsException`. Solusinya memeriksa rentang nomor menu sebelum mengakses array. Untuk beberapa jenis menu, program memakai perulangan dan menjumlahkan setiap subtotal ke `totalBayar`. Validasi dilakukan dengan kondisi nomor menu harus berada pada rentang 1 sampai 6.

- **Pertanyaan 4:** Buat fungsi `hitungDiskon`.
  - **Jawab:** Fungsi sudah diterapkan. Kode `DISKON50` memberikan diskon 50%, `DISKON30` memberikan diskon 30%, dan kode lain selain tanda `-` menampilkan pesan invalid. Member mendapatkan tambahan diskon 10%. Persentase dijumlahkan lalu dikalikan dengan total menggunakan `double` agar perhitungan tidak terpotong akibat pembagian integer. Fungsi mengembalikan nominal diskon bertipe `int`.

---

### 2.4 Percobaan 4: Fungsi Varargs

Parameter `varargs` memungkinkan sebuah fungsi menerima argumen dalam jumlah yang berbeda-beda. Pada Java, penulisannya menggunakan tiga titik (`...`).

#### 2.4.1 Kode Program Java

**PengunjungCafe14.java:**

```java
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
```

#### 2.4.2 Hasil Running / Screenshoot Output

Berikut adalah tampilan *output* setelah program dijalankan:

![Output Percobaan 4](assets/output_percobaan4.png)

#### 2.4.3 Jawaban Pertanyaan / Pertanyaan Refleksi

- **Pertanyaan 1:** Jelaskan penulisan `String... namaPengunjung`. Berapa banyak argumen yang boleh dikirim?
  - **Jawab:** Penulisan tersebut berarti fungsi menerima sejumlah argumen bertipe `String` dan Java akan memperlakukannya sebagai array. Jumlah argumen dapat nol, satu, atau lebih. Pemanggilan `daftarPengunjung()` tanpa argumen tetap berjalan dan menghasilkan daftar kosong, bukan error.

- **Pertanyaan 2:** Buktikan bahwa `namaPengunjung` diperlakukan sebagai array.
  - **Jawab:** Di dalam fungsi, parameter dapat diakses menggunakan indeks dan properti `length`, serta dapat diproses dengan perulangan `for-each`. Array `String[] tamu` juga dapat dikirim langsung ke fungsi varargs. Jadi, varargs pada dasarnya menyediakan cara penulisan pemanggilan fungsi yang lebih praktis untuk menerima array.

- **Pertanyaan 3:** Apa aturan penulisan parameter varargs?
  - **Jawab:**
    1. Parameter varargs harus menjadi parameter terakhir dalam deklarasi fungsi. Karena itu `(String... namaPengunjung, int nomorMeja)` tidak valid.
    2. Dalam satu deklarasi fungsi hanya boleh ada satu parameter varargs. Karena itu `(String... namaPengunjung, int... nomorMeja)` juga tidak valid.

    Bentuk `daftarPengunjung(int nomorMeja, String... namaPengunjung)` valid karena parameter varargs berada di posisi terakhir.

- **Pertanyaan 4:** Buat fungsi `hitungTotalBelanja(int... harga)`.
  - **Jawab:** Fungsi sudah dibuat dengan menjumlahkan seluruh elemen parameter `harga`. Pengujian satu, tiga, dan lima argumen menghasilkan masing-masing Rp15.000, Rp37.000, dan Rp65.000.

---

### 2.5 Percobaan 5: Pembuatan Kode Program dengan Fungsi versus Tanpa Fungsi

Percobaan ini membandingkan program menghitung luas persegi panjang dan volume balok menggunakan kode langsung di `main()` dengan program yang membagi perhitungan menjadi fungsi.

#### 2.5.1 Kode Program Tanpa Fungsi

**HitungBalokTanpaFungsi14.java:**

```java
import java.util.Scanner;

public class HitungBalokTanpaFungsi14 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int p, l, t, luas, volume;

        System.out.print("Masukkan panjang: ");
        p = input.nextInt();

        System.out.print("Masukkan lebar: ");
        l = input.nextInt();

        System.out.print("Masukkan tinggi: ");
        t = input.nextInt();

        luas = p * l;
        System.out.println("Luas persegi panjang adalah " + luas);

        volume = p * l * t;
        System.out.println("Volume balok adalah " + volume);

        input.close();
    }
}
```

#### 2.5.2 Kode Program dengan Fungsi

**HitungBalok14.java:**

```java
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
```

#### 2.5.2 Hasil Running / Screenshoot Output

Berikut adalah tampilan *output* setelah program dijalankan:

**HitungBalokTanpaFungsi14.java:**
![Output Percobaan 5 Tanpa Fungsi](assets/output_percobaan5_tanpafungsi.png)

**HitungBalok14.java:**
![Output Percobaan 5 Dengan Fungsi](assets/output_percobaan5_denganfungsi.png)

#### 2.5.4 Jawaban Pertanyaan / Pertanyaan Refleksi

- **Pertanyaan 1:** Apakah output program tanpa fungsi dan dengan fungsi sama untuk input 4, 3, dan 5? Jelaskan urutan eksekusi versi fungsi.
  - **Jawab:** Ya, kedua program menghasilkan luas persegi panjang 12 dan volume balok 60. Pada versi fungsi, program mulai dari `main()`, membaca panjang, lebar, dan tinggi, lalu memanggil `hitungLuas(p, l)`. Setelah itu `hitungVolume(t, p, l)` dipanggil. Di dalam fungsi tersebut, `hitungLuas(a, b)` dipanggil untuk menghitung luas alas, hasilnya dikalikan tinggi, kemudian dikembalikan ke `main()` untuk ditampilkan.

- **Pertanyaan 2:** Tuliskan output program `LacakFungsi` dan jelaskan urutan pemanggilannya.
  - **Jawab:** Program menghasilkan:

  ```text
  8 7 6
  3 2 1
  ```

  Urutan prosesnya:

  1. `kali2(3)` menghasilkan 6, lalu disimpan pada variabel `a`.
  2. `kali2(1)` menghasilkan 2, kemudian `tambah(a, 2)` menghasilkan 8 dan disimpan pada variabel `b`.
  3. `cetak(b)` dipanggil dengan nilai 8. Karena perulangannya berjalan dari `n` sampai `n - 2`, output pertama adalah `8 7 6`.
  4. Ekspresi `tambah(b, -a) + 1` menghitung `8 + (-6) + 1`, sehingga hasilnya 3.
  5. `cetak(3)` menghasilkan output `3 2 1`.

- **Pertanyaan 3:** Apakah hasil berubah jika `hitungVolume(t, p, l)` diubah menjadi `hitungVolume(p, l, t)`?
  - **Jawab:** Ya, hasil dapat berubah karena posisi argumen menentukan parameter yang menerimanya. Ketiga parameter bertipe `int`, sehingga compiler tidak dapat mengetahui bahwa urutannya keliru. Contoh lain adalah fungsi `hitungGaji(int jumlahHari, int upahPerHari)`: jika kedua argumen tertukar, program tetap dapat dikompilasi tetapi hasil perhitungan menjadi salah. Berbeda dengan `Menu(true, "Andi")`, compiler dapat mendeteksi kesalahan karena tipe argumen tidak sesuai dengan tipe parameter.

- **Pertanyaan 4:** Tambahkan fungsi `hitungLuasPermukaanBalok` dan bandingkan versi dengan fungsi dan tanpa fungsi.
  - **Jawab:** Fungsi sudah ditambahkan dengan rumus `2 × (p × l + p × t + l × t)`. Versi dengan fungsi lebih ringkas dan mudah diperbaiki karena rumus luas persegi panjang cukup ditulis sekali di `hitungLuas()`, kemudian dapat digunakan kembali untuk menghitung luas alas maupun sisi balok. Jika terdapat kesalahan rumus, perbaikan dapat dilakukan pada satu fungsi yang digunakan bersama.

---

## 3: TUGAS

### 3.1 Tugas 1: Program Bangun Ruang Berdasarkan Nomor Presensi (14)

Nomor presensi 14 termasuk genap, sehingga program menggunakan class `KubusLimas14`. Program menyediakan perhitungan luas persegi, volume kubus, luas permukaan kubus, dan volume limas persegi. Menu ditampilkan berulang hingga pengguna memilih 0.

#### 3.1.1 Kode Program Java

**KubusLimas14.java:**

```java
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
```

#### 3.1.2 Hasil Running / Screenshoot Output

Berikut adalah tampilan *output* setelah program dijalankan:

![Output Tugas 1](assets/output_tugas1.png)

#### 3.1.3 Analisis

Program menggunakan fungsi yang saling memanfaatkan. `luasPermukaanKubus()` memanggil `luasPersegi()`, sedangkan `volumeLimasPersegi()` juga menggunakan `luasPersegi()` untuk menghitung luas alas. Tipe `double` digunakan pada volume limas agar hasil pembagian tiga tidak terpotong.

---

### 3.2 Tugas 2: Program Bank Sampah

Program mencatat berat setoran sampah dari sejumlah nasabah. Setiap nasabah mendapatkan saldo berdasarkan berat setoran dengan harga Rp3.000 per kilogram. Program juga menghitung total setoran dan mencari nasabah dengan setoran terbesar.

#### 3.2.1 Kode Program Java

**BankSampah14.java:**

```java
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
```

#### 3.2.2 Tabel Pengujian

| Nasabah | Berat Setoran | Saldo (Rp3.000/kg) |
| :-: | :-: | :-: |
| 1 | 5 kg | Rp15.000 |
| 2 | 8,5 kg | Rp25.500 |
| 3 | 3 kg | Rp9.000 |
| 4 | 10 kg | Rp30.000 |
| **Total** | **26,5 kg** | **Rp79.500** |

Nasabah dengan setoran terbesar adalah nasabah ke-4 dengan berat 10 kg.

#### 3.2.3 Hasil Running / Screenshoot Output

Berikut adalah tampilan *output* setelah program dijalankan:

![Output Tugas 2](assets/output_tugas2.png)

#### 3.2.4 Analisis

Fungsi `inputSetoran()` mengembalikan array `double[]` yang berisi berat setoran. Fungsi `tampilSetoran()` menampilkan setiap data, `totalSetoran()` menjumlahkan seluruh berat, `hitungSaldo()` menghitung saldo setiap nasabah, dan `nasabahTerbanyak()` mengembalikan indeks nasabah dengan setoran terbesar. Penggunaan fungsi membuat setiap proses lebih terpisah dan mudah diperiksa.

---

### 3.3 Tugas 3: Program Rekap Laundry

Program mengolah data berat cucian empat layanan selama enam hari. Data disimpan menggunakan array dua dimensi, sedangkan nama layanan dan harga per kilogram disimpan menggunakan array satu dimensi.

#### 3.3.1 Kode Program Java - Data Tetap

**RekapLaundry14.java:**

```java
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
```

#### 3.3.2 Hasil Running / Screenshoot Output

Berikut adalah tampilan *output* setelah program dijalankan:

![Output Tugas 3](assets/output_tugas3.png)

#### 3.3.3 Modifikasi Program - Jumlah Layanan dan Hari Dinamis

**RekapLaundryDinamis14.java:**

```java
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
```

#### 3.3.4 Hasil Running / Screenshoot Output

Berikut adalah tampilan *output* setelah program dijalankan:

![Output Tugas 3 Dinamis](assets/output_tugas3_dinamis.png)

#### 3.3.5 Analisis

Array dua dimensi digunakan karena data berat cucian memiliki dua kategori, yaitu layanan dan hari. Array satu dimensi digunakan untuk menyimpan nama layanan dan harga per kilogram. Fungsi `totalPerLayanan()` menghitung total berat setiap layanan, sedangkan `hariTersibuk()` menjumlahkan berat seluruh layanan pada setiap hari. Program dinamis menggunakan ukuran array berdasarkan input sehingga jumlah layanan dan hari tidak harus selalu empat dan enam.

---

## 4: KESIMPULAN

Berdasarkan hasil praktikum Jobsheet 12 - Fungsi 1, dapat disimpulkan bahwa:

1. **Fungsi tanpa parameter** dapat digunakan untuk menjalankan perintah tanpa menerima data dari pemanggil. Fungsi tersebut tidak harus bertipe `void`, karena dapat menggunakan tipe data lain seperti `int` jika perlu mengembalikan nilai.

2. **Parameter dan argumen** memungkinkan fungsi menerima data dari bagian program lain. Tipe dan urutan argumen harus sesuai dengan parameter yang dideklarasikan agar pemanggilan fungsi dapat dikompilasi dengan benar.

3. **Nilai kembalian (`return`)** digunakan ketika hasil fungsi perlu dipakai kembali, misalnya untuk menghitung total harga, diskon, volume, dan pendapatan. Fungsi bertipe selain `void` harus mengembalikan nilai yang sesuai.

4. **Varargs (`...`)** memungkinkan fungsi menerima argumen dalam jumlah yang bervariasi. Di dalam fungsi, parameter varargs diperlakukan sebagai array dan dapat diproses menggunakan perulangan.

5. **Penggunaan fungsi membuat program lebih terstruktur dan mudah digunakan kembali.** Proses yang sama dapat dipanggil berkali-kali tanpa menulis ulang seluruh perintah. Fungsi juga memudahkan pengujian, pembacaan, dan perbaikan kode.

6. **Penerapan fungsi pada studi kasus** seperti kafe, bangun ruang, bank sampah, dan laundry menunjukkan bahwa program dapat dibagi menjadi beberapa bagian sesuai tugasnya. Setiap fungsi memiliki tanggung jawab tertentu sehingga alur program lebih mudah dipahami dan dikembangkan.
