package Pertemuan10;

public class HewanBerjalan extends Hewan {
    private double kecepatanLari; // km/jam

    public HewanBerjalan(String nama, String jenisMakanan, double berat, double kecepatanLari) {
        super(nama, jenisMakanan, berat);
        this.kecepatanLari = kecepatanLari;
    }

    @Override
    public void bergerak() {
        // Memanggil metode PROTECTED milik superclass
        tulisLog("Berjalan");
        System.out.println("-> " + nama + " (berat " + getBerat() + " kg) berlari dengan kecepatan " + kecepatanLari + " km/jam.");
    }
}

