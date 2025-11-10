/**
 * Kelas Calculator digunakan untuk melakukan operasi aritmatika dasar.
 * Menunjukkan penggunaan prinsip Clean Code dengan metode yang sederhana dan jelas.
 */
public class Calculator {

    /**
     * Menjumlahkan dua bilangan bulat.
     * @param a bilangan pertama
     * @param b bilangan kedua
     * @return hasil penjumlahan a dan b
     */
    public int tambah(int a, int b) {
        return a + b;
    }

    /**
     * Mengurangi dua bilangan bulat.
     * @param a bilangan pertama
     * @param b bilangan kedua
     * @return hasil pengurangan a - b
     */
    public int kurang(int a, int b) {
        return a - b;
    }

    /**
     * Melakukan pembagian dua bilangan bulat.
     * @param a pembilang
     * @param b penyebut
     * @return hasil pembagian
     * @throws ArithmeticException jika b = 0
     */
    public double bagi(double a, double b) throws ArithmeticException {
        if (b == 0) {
            throw new ArithmeticException("Tidak dapat membagi dengan nol.");
        }
        return a / b;
    }
}
