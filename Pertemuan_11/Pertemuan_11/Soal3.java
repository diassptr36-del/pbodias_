import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();
                System.out.println("Umur: " + umur);
                break;
            } catch (InputMismatchException e) {   // exception spesifik ditulis lebih dulu
                System.out.println("Harus berupa angka!");
                sc.nextLine();                      // kosongkan buffer Scanner
            } catch (Exception e) {                // exception umum ditulis terakhir
                System.out.println("Terjadi error lain.");
            }
        }
    }
}
