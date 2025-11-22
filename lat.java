import java.util.Scanner;

public class lat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pilihan;

        double jumlahProyek = 0.0, tarifProyek = 0.0, bonus = 0.0, biayaAplikasi = 0.0, biayaInternet = 0.0,
                totalKotor = 0.0, sisaKotor = 0.0, bersihBulanan = 0.0;

        do {
            System.out.println();
            System.out.println("Silahkan Pilih Menu untuk Menghitung Pendapatan Anda");
            System.out.println("1. Hitung Pendapatan Bersih per Bulan");
            System.out.println("2. Hitung Pendapatan Bersih per Tahun");
            System.out.println("3. Tampilkan Total Potongan Platform Setahun");
            System.out.println("4. Keluar Program");
            System.out.print("\nPilih Menu: ");
            pilihan = sc.nextInt();

            if (pilihan >= 5) {
                System.out.println("\nPilihan tidak valid");
            }

            switch (pilihan) {
                case 1:

                    System.out.print("Jumlah proyek: ");
                    jumlahProyek = sc.nextDouble();
                    System.out.print("Tarif per Proyek: ");
                    tarifProyek = sc.nextDouble();
                    System.out.print("Bonus Revisi: ");
                    bonus = sc.nextDouble();
                    System.out.print("Biaya Langganan Aplikasi Desain: ");
                    biayaAplikasi = sc.nextDouble();
                    System.out.print("Biaya Internet: ");
                    biayaInternet = sc.nextDouble();

                    jumlahProyek *= tarifProyek;
                    totalKotor = jumlahProyek * 0.12;
                    sisaKotor = totalKotor - biayaAplikasi - biayaInternet;
                    bersihBulanan = sisaKotor;

                    if (bersihBulanan <= biayaAplikasi || bersihBulanan <= biayaInternet) {
                        System.out.println(
                                "\nPendapatan Kotor: " + bersihBulanan + "\nPeringatan Pendapatan Bersih per Bulanan: "
                                        + bersihBulanan);
                    } else {
                        System.out.println(
                                "\nPendapatan Kotor: " + bersihBulanan + "\nPendapatan Bersih per Bulanan: "
                                        + bersihBulanan);
                    }

                    break;
                case 2:
                    bersihBulanan = sisaKotor;

                    if (bersihBulanan == 0) {
                        System.out.println("Data belum tersedia");
                    } else {
                        bersihBulanan *= 12;
                        if (bersihBulanan <= biayaAplikasi || bersihBulanan <= biayaInternet) {
                            System.out.println("Peringatan Pendapatan Bersih Per Tahun: " + bersihBulanan);
                        } else {
                            System.out.println("Pendapatan Bersih per Tahun: " + bersihBulanan);
                        }
                    }
                    break;
                case 3:
                    bersihBulanan = sisaKotor;
                    if (bersihBulanan == 0) {
                        System.out.println("Data belum tersedia");
                    } else {
                        double totalPotongan = (totalKotor * 0.12) * 12;
                        System.out.println("Total potongan: " + totalPotongan);
                    }
                    break;
                case 4:

                    break;

                default:
                    break;
            }
        } while (pilihan != 4);
    }
}