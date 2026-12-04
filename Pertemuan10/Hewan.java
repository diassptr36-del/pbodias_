package Pertemuan10;

public abstract class Hewan {
    protected String nama;          // dipakai langsung di subclass
    private String jenisMakanan;
    private double berat;

    public Hewan(String nama, String jenisMakanan, double berat) {
        this.nama = nama;
        this.jenisMakanan = jenisMakanan;
        this.berat = berat;
    }

    public String getNama() {
        return nama;
    }

    public String getJenisMakanan() {
        return jenisMakanan;
    }

    public double getBerat() {       // dipanggil di HewanBerjalan
        return berat;
    }

    // Method PROTECTED, dipanggil subclass lewat tulisLog(...) / super.tulisLog(...)
    protected void tulisLog(String aktivitas) {
        System.out.println("[LOG] " + nama + " sedang " + aktivitas);
    }

    public void tampilkanInfo() {    // dipanggil di Main
        System.out.println("Nama    : " + nama);
        System.out.println("Makanan : " + jenisMakanan);
        System.out.println("Berat   : " + berat + " kg");
    }

    // Method PUBLIC yang di-override subclass (polymorphism)
    public abstract void bergerak();
}