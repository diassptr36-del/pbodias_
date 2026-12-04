
package pendaki;

public class peserta {
    private String nama, paket, statusPembayaran;
    private int jumlahPeserta, kuota;
    private double harga, totalBiaya;
    private boolean sudahPesan;

    // Constructor
    public peserta() {
        nama = "";
        paket = "";
        statusPembayaran = "Belum Bayar";
        jumlahPeserta = 0;
        kuota = 12;
        harga = 0;
        totalBiaya = 0;
        sudahPesan = false;
    }

    // Getter dan Setter
    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getPaket() {
        return paket;
    }

    public void setPaket(String paket) {
        this.paket = paket;
    }

    public int getJumlahPeserta() {
        return jumlahPeserta;
    }

    public void setJumlahPeserta(int jumlahPeserta) {
        if (jumlahPeserta > 0 && jumlahPeserta <= kuota) {
            this.jumlahPeserta = jumlahPeserta;
        }
    }

    public double getTotalBiaya() {
        return totalBiaya;
    }

    public void setTotalBiaya(double totalBiaya) {
        if (totalBiaya >= 0) {
            this.totalBiaya = totalBiaya;
        }
    }

    public String getStatusPembayaran() {
        return statusPembayaran;
    }

    // Informasi pendakian
    public void infoPendakian() {
        System.out.println("\n=== INFORMASI PENDAKIAN ===");
        System.out.println("Tujuan       : Gunung Gede");
        System.out.println("Ketinggian   : 2.958 mdpl");
        System.out.println("Durasi       : 2 hari");
        System.out.println("Kuota        : " + kuota + " orang");
        System.out.println("1. Hemat     : Rp250.000/orang");
        System.out.println("2. Standar   : Rp350.000/orang");
        System.out.println("3. Premium   : Rp500.000/orang");
    }

    // Pemesanan paket
    public void pesanPaket(String nama, int pilihan,
                           int jumlahPeserta) {
        if (sudahPesan) {
            System.out.println("Anda sudah memiliki pesanan.");
            return;
        }

        if (nama.trim().isEmpty()) {
            System.out.println("Nama tidak boleh kosong!");
            return;
        }

        if (jumlahPeserta <= 0 || jumlahPeserta > kuota) {
            System.out.println("Jumlah peserta harus 1 sampai " 
                               + kuota + " orang.");
            return;
        }

        switch (pilihan) {
            case 1:
                paket = "Hemat";
                harga = 250000;
                break;
            case 2:
                paket = "Standar";
                harga = 350000;
                break;
            case 3:
                paket = "Premium";
                harga = 500000;
                break;
            default:
                System.out.println("Pilihan paket tidak valid!");
                return;
        }

        setNama(nama);
        setJumlahPeserta(jumlahPeserta);

        totalBiaya = harga * jumlahPeserta;

        if (jumlahPeserta >= 8) {
            totalBiaya -= totalBiaya * 0.10;
        }

        setTotalBiaya(totalBiaya);
        statusPembayaran = "Belum Bayar";
        sudahPesan = true;

        System.out.println("Pemesanan berhasil!");
        System.out.printf("Total biaya: Rp%.0f%n", totalBiaya);
    }

    // Melakukan pembayaran
    public void bayarPesanan() {
        if (!sudahPesan) {
            System.out.println("Silakan pesan paket terlebih dahulu.");
            return;
        }

        if (statusPembayaran.equals("Lunas")) {
            System.out.println("Pesanan sudah dibayar.");
            return;
        }

        statusPembayaran = "Lunas";
        System.out.println("Pembayaran berhasil!");
        System.out.println("Status pembayaran: " + statusPembayaran);
    }

    // Ringkasan pesanan
    public void ringkasanPesanan() {
        if (!sudahPesan) {
            System.out.println("Belum ada pesanan.");
            return;
        }

        System.out.println("\n=== RINGKASAN PESANAN ===");
        System.out.println("Nama pemesan : " + nama);
        System.out.println("Paket        : " + paket);
        System.out.println("Harga/orang : Rp" + (int) harga);
        System.out.println("Jumlah orang : " + jumlahPeserta);
        System.out.printf("Total biaya  : Rp%.0f%n", totalBiaya);
        System.out.println("Pembayaran   : " + statusPembayaran);
    }
}
