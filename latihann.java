import java.util.Scanner;

public class latihann {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double gajiPokok = 0;
        double tTransport = 0;
        double tMakan = 0;
        double gajiBersihBulanan = 0;
        boolean dataTersedia = false;
        boolean ulang = true;

        while (ulang) {

            System.out.println("========== MENU ==========");
            System.out.println("1. Hitung Gaji Per Bulan");
            System.out.println("2. Hitung Gaji Per Tahun");
            System.out.println("3. Tampilkan Total Potongan Kesehatan Setahun");
            System.out.println("4. Keluar Program");
            System.out.print("Pilih menu (1-4): ");
            int menu = sc.nextInt();

            switch (menu) {
                case 1:
                    System.out.print("Masukkan gaji pokok: ");
                    gajiPokok = sc.nextDouble();

                    System.out.print("Masukkan tunjangan transport: ");
                    tTransport = sc.nextDouble();

                    System.out.print("Masukkan tunjangan makan: ");
                    tMakan = sc.nextDouble();

                    double potongan = gajiPokok * 0.10;
                    gajiBersihBulanan = (gajiPokok - potongan) + tTransport + tMakan;

                    System.out.println("=== Hasil Gaji Per Bulan ===");
                    System.out.printf("Gaji Bersih Per Bulan: ", gajiBersihBulanan);

                    if (gajiBersihBulanan < 5000000) {
                        System.out.println("Pendapatan Rendah");
                    } else if (gajiBersihBulanan <= 10000000) {
                        System.out.println("Pendapatan Sedang");
                    } else {
                        System.out.println("Pendapatan Besar");
                    }

                    dataTersedia = true;
                    break;
                case 2:
                    if (!dataTersedia) {
                        System.out.println("Data gaji bulanan belum tersedia.");
                    } else {
                        System.out.println("=== Gaji Per Tahun ===");
                        double gajiTahun = gajiBersihBulanan * 12;

                        System.out.printf("Total Gaji Bersih Setahun: %.2f\n", gajiTahun);

                        if (gajiBersihBulanan < 5000000) {
                            System.out.println("Pendapatan Rendah");
                        } else if (gajiBersihBulanan <= 10000000) {
                            System.out.println("Pendapatan Sedang");
                        } else {
                            System.out.println("Pendapatan Besar");
                        }
                    }
                    break;
                case 3:
                    if (!dataTersedia) {
                        System.out.println("Data gaji bulanan belum tersedia.");
                    } else {
                        System.out.println("=== Potongan Kesehatan ===");
                        double potBulanan = gajiPokok * 0.10;
                        double potSetahun = potBulanan * 12;

                        System.out.printf("Total Potongan Kesehatan Setahun:", potSetahun);
                    }
                    break;
                case 4:
                    System.out.println("Anda keluar dari program.");
                    ulang = false;
                    continue;

                default:
                    System.out.println("Pilihan tidak valid.");
            }
            System.out.print("\nApakah ingin kembali ke menu utama? (y/n): ");
            String jawab = sc.next().toLowerCase();

            if (!jawab.equals("y")) {
                ulang = false;
                System.out.println("Program selesai.");
            }

            System.out.println();
        }

        sc.close();
    }
}
