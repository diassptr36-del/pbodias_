package Pertemuan10;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Hewan[] daftarHewan = new Hewan[20];
        int jumlah = 0;
        int menu = -1;

        while (menu != 0) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Tambah hewan");
            System.out.println("2. Tampilkan semua hewan");
            System.out.println("3. Gerakkan semua hewan");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            menu = Integer.parseInt(input.nextLine());

            if (menu == 1) {
                if (jumlah == 20) {
                    System.out.println("Data penuh!");
                } else {
                    // Pilih habitat
                    System.out.println("\nPilih habitat:");
                    System.out.println("1. Air");
                    System.out.println("2. Darat");
                    System.out.println("3. Udara");
                    System.out.print("Habitat: ");
                    int habitat = Integer.parseInt(input.nextLine());

                    while (habitat < 1 || habitat > 3) {
                        System.out.print("Pilihan salah, ulangi (1-3): ");
                        habitat = Integer.parseInt(input.nextLine());
                    }

                    // Data umum
                    System.out.print("Nama hewan: ");
                    String nama = input.nextLine();

                    System.out.println("\nPilih jenis makanan:");
                    System.out.println("1. Herbivora");
                    System.out.println("2. Karnivora");
                    System.out.println("3. Omnivora");
                    System.out.println("4. Planktivora");
                    System.out.print("Makanan: ");
                    int pilihMakanan = Integer.parseInt(input.nextLine());

                    String makanan;
                    if (pilihMakanan == 1) {
                        makanan = "Herbivora";
                    } else if (pilihMakanan == 2) {
                        makanan = "Karnivora";
                    } else if (pilihMakanan == 3) {
                        makanan = "Omnivora";
                    } else {
                        makanan = "Planktivora";
                    }

                    System.out.print("Berat (kg): ");
                    double berat = Double.parseDouble(input.nextLine());

                    // Data khusus sesuai habitat
                    if (habitat == 1) {
                        System.out.print("Kedalaman selam maksimal (meter): ");
                        int kedalaman = Integer.parseInt(input.nextLine());
                        daftarHewan[jumlah] = new HewanBerenang(nama, makanan, berat, kedalaman);
                    } else if (habitat == 2) {
                        System.out.print("Kecepatan lari (km/jam): ");
                        double kecepatan = Double.parseDouble(input.nextLine());
                        daftarHewan[jumlah] = new HewanBerjalan(nama, makanan, berat, kecepatan);
                    } else {
                        System.out.print("Ketinggian terbang (meter): ");
                        int tinggi = Integer.parseInt(input.nextLine());
                        daftarHewan[jumlah] = new HewanTerbang(nama, makanan, berat, tinggi);
                    }

                    jumlah++;
                    System.out.println("Hewan berhasil ditambahkan.");
                }

            } else if (menu == 2) {
                if (jumlah == 0) {
                    System.out.println("Belum ada data hewan.");
                } else {
                    for (int i = 0; i < jumlah; i++) {
                        System.out.println("\nHewan ke-" + (i + 1));
                        daftarHewan[i].tampilkanInfo();
                    }
                }

            } else if (menu == 3) {
                if (jumlah == 0) {
                    System.out.println("Belum ada data hewan.");
                } else {
                    for (int i = 0; i < jumlah; i++) {
                        daftarHewan[i].bergerak(); // polymorphism
                        System.out.println("-----------------------------");
                    }
                }

            } else if (menu == 0) {
                System.out.println("Program selesai.");

            } else {
                System.out.println("Menu tidak ada.");
            }
        }

        input.close();
    }
}
