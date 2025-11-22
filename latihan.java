import java.util.Scanner;
public class latihan {
    public static void main(String[] args) {
        Scanner ns = new Scanner(System.in);
        System.out.print("Masukan gaji pokok = ");
        double pokok = ns.nextDouble();

        System.out.print("Masukan tunjangan transport =");
        double transport = ns.nextDouble();

        System.out.print("Masukan tunjangan makan =");
        double makan = ns.nextDouble();

        double potongan = 0.1 * pokok;

        double gajiBersih = (pokok + transport + makan) - potongan;
        
        System.out.println("Hasil Gaji Bersih = " + gajiBersih);

    }
}