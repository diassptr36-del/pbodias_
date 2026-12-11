public class Soal1 {
    public static void main(String[] args) {
        int[] angka = {10, 20, 30};
        try {
            System.out.println("A");
            System.out.println(angka[3]);   // index 3 tidak ada -> exception
            System.out.println("B");        // tidak dijalankan
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("C");
        } finally {
            System.out.println("D");        // selalu dijalankan
        }
        System.out.println("E");
    }
}
