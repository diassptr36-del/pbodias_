
package pendaki;

import java.util.Scanner;

public class trip {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Membuat object class peserta
        peserta data = new peserta();

        int pilihan;

        do {
            System.out.println("\n=== PEMESANAN PENDAKIAN GUNUNG GEDE ===");
            System.out.println("1. Lihat Informasi Pendakian");
            System.out.println("2. Pesan Paket Pendakian");
            System.out.println("3. Lihat Total Biaya");
            System.out.println("4. Bayar Pesanan");
            System.out.println("5. Lihat Ringkasan Pesanan");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    data.infoPendakian();
                    break;

                case 2:
                    System.out.print("Nama pemesan: ");
                    String nama = input.nextLine();

                    System.out.println("1. Hemat   - Rp250.000/orang");
                    System.out.println("2. Standar - Rp350.000/orang");
                    System.out.println("3. Premium - Rp500.000/orang");
                    System.out.print("Pilih paket: ");
                    int paket = input.nextInt();

                    System.out.print("Jumlah pendaki: ");
                    int jumlah = input.nextInt();
                    input.nextLine();

                    data.pesanPaket(nama, paket, jumlah);
                    break;

                case 3:
                    System.out.printf("Total biaya: Rp%.0f%n",
                                      data.getTotalBiaya());
                    break;

                case 4:
                    data.bayarPesanan();
                    break;

                case 5:
                    data.ringkasanPesanan();
                    break;

                case 0:
                    System.out.println("Terima kasih telah menggunakan layanan kami!");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }

        } while (pilihan != 0);

        input.close();
    }
}
