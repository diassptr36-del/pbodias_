package Pertemuan10;

public class HewanBerenang extends Hewan {
    private int kedalamanMaks; // meter

    public HewanBerenang(String nama, String jenisMakanan, double berat, int kedalamanMaks) {
        super(nama, jenisMakanan, berat);
        this.kedalamanMaks = kedalamanMaks;
    }

    @Override
    public void bergerak() {
        // Memanggil metode PROTECTED milik superclass menggunakan super
        super.tulisLog("Berenang");
        System.out.println("-> " + getNama() + " menyelam hingga kedalaman " + kedalamanMaks + " meter, memakan " + getJenisMakanan() + ".");
    }
}
