public class Soal2 {
    public static void main(String[] args) {
        // 1. ArithmeticException
        try {
            int hasil = 15 / 0;
        } catch (Exception e) {
            System.out.println("1. " + e.getClass().getSimpleName());
        }

        // 2. NullPointerException
        try {
            String nama = null;
            System.out.println(nama.length());
        } catch (Exception e) {
            System.out.println("2. " + e.getClass().getSimpleName());
        }

        // 3. NumberFormatException
        try {
            int nilai = Integer.parseInt("sepuluh");
        } catch (Exception e) {
            System.out.println("3. " + e.getClass().getSimpleName());
        }

        // 4. ArrayIndexOutOfBoundsException
        try {
            int[] data = {1, 2};
            System.out.println(data[5]);
        } catch (Exception e) {
            System.out.println("4. " + e.getClass().getSimpleName());
        }
    }
}
