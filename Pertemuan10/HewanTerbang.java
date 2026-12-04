package Pertemuan10;
public class HewanTerbang extends Hewan {
    private int ketinggianTerbang; // meter

    public HewanTerbang(String nama, String jenisMakanan, double berat, int ketinggianTerbang) {
        super(nama, jenisMakanan, berat);
        this.ketinggianTerbang = ketinggianTerbang;
    }

    @Override
    public void bergerak() {
        // Memanggil metode PROTECTED milik superclass
        tulisLog("Terbang");
        System.out.println("-> " + getNama() + " terbang di ketinggian " + ketinggianTerbang + " meter sambil mencari " + getJenisMakanan() + ".");
    }
}
