# JOBSHEET LATIHAN - ARRAY 1 DIMENSI, ARRAY 2 DIMENSI, DAN FUNCTION (PERTEMUAN 15)

**Identitas Mahasiswa:**

- **Nama:** Fabianugerah Bainasshiddiq
- **NIM:** 264107020026
- **Kelas / No. Presensi:** 1D / 14

---

## 1: TUJUAN PRAKTIKUM

Berikut adalah tujuan pelaksanaan praktikum pada bab ini:

1. Mahasiswa mampu mereview konsep array 1 dimensi, array 2 dimensi, dan function dalam bahasa Java.
2. Mahasiswa mampu memilih struktur array yang tepat (1 dimensi atau 2 dimensi) sesuai kebutuhan studi kasus.
3. Mahasiswa mampu memisahkan logika program ke dalam function yang dipanggil dari `main`.

---

## 2: TUGAS MANDIRI

Berikut adalah daftar tugas yang dikerjakan pada Jobsheet ini:

- [x] **Tugas 1: Evaluasi Kecepatan Internet Satu Pelanggan**
Program menerima 5 hasil uji kecepatan (Mbps) ke dalam array 1 dimensi, menghitung jumlah uji gagal (nilai 0), menghitung rata-rata uji yang berhasil, lalu menentukan status LAYAK jika rata-rata ≥ 20, selain itu TIDAK LAYAK. Perhitungan rata-rata dan penentuan status dipisah ke dalam function `hitungRataRata` dan `tentukanStatus`. Simpan dengan nama file: **Internet14.java**.

- [x] **Tugas 2: Rekap Jam Kerja Beberapa Pegawai**
Program menerima jumlah pegawai di awal, lalu nama dan jam kerja hari 1 sampai 5 tiap pegawai ke dalam array 2 dimensi `[jumlah pegawai][5]` (jam harus 0–12). Ditampilkan jam terbanyak per hari dan status LEMBUR (total > 40) untuk tiap pegawai, serta total jam seluruh pegawai per hari dan hari dengan total tertinggi. Memakai function `cariJamTerbanyak` dan `tentukanStatusLembur`. Simpan dengan nama file: **Pegawai_14.java**.

- [x] **Tugas 3: Rekap Nilai Mahasiswa Menggunakan Function**
Program menerima data mahasiswa secara berulang selama dijawab `y` pada pertanyaan "Tambah mahasiswa? (y/t):". Nilai Akhir = 35% Kuis + 15% UTS + 30% UAS + 20% rata-rata Tugas, status LULUS jika NA > 50. Memakai function `hitungNilaiAkhir` dan `tentukanStatus`, lalu menampilkan jumlah mahasiswa, jumlah lulus, dan jumlah tidak lulus. Simpan dengan nama file: **NilaiMhs14.java**.

### 2.1 Tugas 1: Evaluasi Kecepatan Internet Satu Pelanggan

Program menyimpan 5 hasil uji ke dalam array `double[] hasilUji`, menghitung `jumlahGagal`, lalu memanggil `hitungRataRata` dan `tentukanStatus` dari `main`. Jika semua uji gagal, rata-rata dianggap 0 sehingga tidak terjadi pembagian dengan nol.

#### 2.1.1 Kode Program Java

```java
import java.util.Scanner;

public class Internet14 {

    // Menghitung rata-rata kecepatan dari uji yang berhasil saja
    public static double hitungRataRata(double[] hasilUji, int jumlahGagal) {
        double total = 0;
        int jumlahBerhasil = hasilUji.length - jumlahGagal;

        for (double nilai : hasilUji) {
            total += nilai;
        }

        if (jumlahBerhasil == 0) {
            return 0;
        }
        return total / jumlahBerhasil;
    }

    // Menentukan status berdasarkan rata-rata
    public static String tentukanStatus(double rataRata) {
        if (rataRata >= 20) {
            return "LAYAK";
        } else {
            return "TIDAK LAYAK";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] hasilUji = new double[5];
        int jumlahGagal = 0;

        for (int i = 0; i < 5; i++) {
            System.out.print("Uji ke-" + (i + 1) + " (Mbps): ");
            hasilUji[i] = sc.nextDouble();
            if (hasilUji[i] == 0) {
                jumlahGagal++;
            }
        }

        double rataRata = hitungRataRata(hasilUji, jumlahGagal);
        String status = tentukanStatus(rataRata);

        System.out.println("==============================");
        System.out.println("Jumlah uji gagal     : " + jumlahGagal);
        System.out.println("Rata-rata uji berhasil: " + rataRata + " Mbps");
        System.out.println("Status               : " + status);

        sc.close();
    }
}
```

#### 2.1.2 Tabel Pengujian Parameter Output

| Uji | Input (Uji 1–5) | Uji Gagal | Rata-rata Uji Berhasil | Status |
| :-: | :-: | :-: | :-: | :-: |
| 1 | 25, 0, 30, 20, 0 | 2 | 25.0 | LAYAK |
| 2 | 0, 0, 0, 0, 0 | 5 | 0.0 | TIDAK LAYAK |
| 3 | 10, 15, 0, 5, 0 | 2 | 10.0 | TIDAK LAYAK |

#### 2.1.3 Hasil Running / Screenshot Output

![Output Tugas 1](assets/output_tugas1.png)

---

### 2.2 Tugas 2: Rekap Jam Kerja Beberapa Pegawai

Data disimpan pada `int[][] jam` dengan baris = pegawai dan kolom = hari, serta array `String[] nama` untuk nama pegawai. Validasi jam memakai `do-while` agar input diminta ulang pada hari yang sama sampai bernilai 0–12. Total per hari diakumulasi pada array `totalPerHari` saat rekap per pegawai.

#### 2.2.1 Kode Program Java

```java
import java.util.Scanner;

public class Pegawai_14 {

    // Mengembalikan jam kerja terbanyak dalam sehari dari satu pegawai
    public static int cariJamTerbanyak(int[] jamKerja) {
        int maks = jamKerja[0];
        for (int i = 1; i < jamKerja.length; i++) {
            if (jamKerja[i] > maks) {
                maks = jamKerja[i];
            }
        }
        return maks;
    }

    // LEMBUR jika total jam kerja > 40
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
        sc.nextLine(); // buang sisa newline

        if (jumlahPegawai < 1) {
            System.out.println("Jumlah pegawai minimal 1.");
            sc.close();
            return;
        }

        String[] nama = new String[jumlahPegawai];
        int[][] jam = new int[jumlahPegawai][5];

        // Input data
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
            sc.nextLine(); // buang sisa newline sebelum input nama berikutnya
        }

        // Rekap per pegawai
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

        // Rekap per hari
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
```

#### 2.2.2 Tabel Pengujian Parameter Output

| Uji | Data Input | Hasil |
| :-: | :-: | :-: |
| 1 | 2 pegawai: Sari (8, 9, 10, 8, 9); Joko (7, 8, 8, 6, 8) | Sari: total 44, terbanyak 10, LEMBUR. Joko: total 37, terbanyak 8, TIDAK LEMBUR. Total per hari 15, 17, 18, 14, 17; hari tertinggi hari 3 (18 jam) |
| 2 | Joko hari 3 diinput 13 (ditolak), lalu 8 | "Jam tidak valid, ulangi!" muncul, input hari 3 diminta ulang |

#### 2.2.3 Hasil Running / Screenshot Output

![Output Tugas 2](assets/output_tugas2.png)

---

### 2.3 Tugas 3: Rekap Nilai Mahasiswa Menggunakan Function

Jumlah mahasiswa tidak ditentukan di awal sehingga memakai `do-while` yang berhenti ketika jawaban bukan `y`. Function `inputNilai` ditambahkan sebagai pembantu agar validasi 0–100 tidak ditulis berulang untuk Kuis, UTS, UAS, dan 5 nilai Tugas.

#### 2.3.1 Kode Program Java

```java
import java.util.Scanner;

public class NilaiMhs14 {

    // NA = 35% Kuis + 15% UTS + 30% UAS + 20% rata-rata Tugas
    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return 0.35 * kuis + 0.15 * uts + 0.30 * uas + 0.20 * rataTugas;
    }

    // LULUS jika NA > 50
    public static String tentukanStatus(double nilaiAkhir) {
        if (nilaiAkhir > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    // Membaca nilai 0-100 dengan validasi ulang
    public static double inputNilai(Scanner sc, String label) {
        double nilai;
        do {
            System.out.print(label + ": ");
            nilai = sc.nextDouble();
            if (nilai < 0 || nilai > 100) {
                System.out.println("Nilai tidak valid (harus 0-100), ulangi!");
            }
        } while (nilai < 0 || nilai > 100);
        return nilai;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int jumlahMhs = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;
        String lagi;

        do {
            System.out.println("--- Mahasiswa ke-" + (jumlahMhs + 1) + " ---");
            System.out.print("Nama: ");
            String nama = sc.nextLine();
            double kuis = inputNilai(sc, "Nilai Kuis");
            double uts = inputNilai(sc, "Nilai UTS");
            double uas = inputNilai(sc, "Nilai UAS");

            double totalTugas = 0;
            for (int i = 1; i <= 5; i++) {
                totalTugas += inputNilai(sc, "Nilai Tugas " + i);
            }
            double rataTugas = totalTugas / 5;

            double na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(na);

            System.out.println("Nama        : " + nama);
            System.out.printf("Nilai Akhir : %.2f%n", na);
            System.out.println("Status      : " + status);
            System.out.println("------------------------------");

            jumlahMhs++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            System.out.print("Tambah mahasiswa? (y/t): ");
            lagi = sc.next();
            sc.nextLine(); // buang sisa newline sebelum input nama berikutnya
        } while (lagi.equalsIgnoreCase("y"));

        System.out.println("==============================");
        System.out.println("Jumlah mahasiswa : " + jumlahMhs);
        System.out.println("Jumlah lulus     : " + jumlahLulus);
        System.out.println("Jumlah tidak lulus: " + jumlahTidakLulus);

        sc.close();
    }
}
```

#### 2.3.2 Tabel Pengujian Parameter Output

| Uji | Data Input | Hasil |
| :-: | :-: | :-: |
| 1 | Budi Santoso: Kuis 80, UTS 70, UAS 90, Tugas 100, 90, 80, 70, 60 | Rata-rata tugas 80, NA 81.50, LULUS |
| 2 | Ani: Kuis 20, UTS 30, UAS 40, Tugas 150 (ditolak), 50, 50, 50, 50, 50 | Nilai 150 ditolak, rata-rata tugas 50, NA 33.50, TIDAK LULUS |
| 3 | Jawaban "Tambah mahasiswa?" = `t` setelah mahasiswa ke-2 | Jumlah mahasiswa 2, lulus 1, tidak lulus 1 |

#### 2.3.3 Hasil Running / Screenshot Output

![Output Tugas 3](assets/output_tugas3.png)

---

## 3: KESIMPULAN

Berdasarkan hasil praktikum Jobsheet Latihan Pertemuan 15, dapat disimpulkan bahwa:

1. **Array 1 dimensi** cocok untuk data sejenis dalam satu daftar, seperti 5 hasil uji kecepatan pada Tugas 1. Elemen diakses lewat satu indeks dan dapat diproses dengan `for` biasa maupun `for-each`.

2. **Array 2 dimensi** cocok untuk data berbentuk tabel, seperti jam kerja pegawai (baris = pegawai, kolom = hari) pada Tugas 2. Penjumlahan per baris menghasilkan total tiap pegawai, sedangkan penjumlahan per kolom menghasilkan total tiap hari.

3. **Function** memisahkan logika dari `main` sehingga program lebih rapi, mudah diuji, dan dapat dipakai ulang. Contohnya `hitungRataRata`, `tentukanStatus`, `cariJamTerbanyak`, `tentukanStatusLembur`, dan `hitungNilaiAkhir`. Function menerima data lewat parameter (termasuk array) dan mengembalikan hasil lewat `return`.

4. **Validasi input dengan `do-while`** memastikan pengguna diminta mengulang sampai nilai valid (jam 0–12, nilai 0–100), karena pengecekan baru dilakukan setelah input dibaca minimal sekali.

5. **Penanganan kasus batas** perlu diperhatikan, misalnya pembagian dengan nol saat semua uji gagal pada Tugas 1, serta sisa karakter *newline* setelah `nextInt()` atau `next()` yang harus dibuang dengan `nextLine()` sebelum membaca nama pada Tugas 2 dan Tugas 3.
