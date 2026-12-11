import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {   // ulangi input sampai pembagian berhasil
            try {
                System.out.print("Masukkan bilangan a: ");
                int a = sc.nextInt();
                System.out.print("Masukkan bilangan b: ");
                int b = sc.nextInt();

                int hasil = a / b;   // bisa memicu ArithmeticException jika b = 0
                System.out.println("Hasil " + a + " / " + b + " = " + hasil);
                break;               // pembagian berhasil, keluar dari loop

            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa angka bulat!");
                sc.nextLine();       // kosongkan buffer agar tidak infinite loop
            } catch (ArithmeticException e) {
                System.out.println("Pembagian dengan 0 tidak diperbolehkan!");
            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }
        sc.close();
    }
}
