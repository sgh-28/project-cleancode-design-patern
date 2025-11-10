/**
 * Kelas utama yang menjalankan program utama proyek ini.
 * Program ini menunjukkan contoh sederhana penggunaan Clean Code dan dokumentasi JavaDocs.
 * @author 
 * @version 1.0
 */
public class Main {

    /**
     * Metode utama untuk menjalankan aplikasi.
     * @param args argumen baris perintah
     */
    public static void main(String[] args) {
        System.out.println("=== Demo Dokumentasi JavaDocs ===");

        Calculator calc = new Calculator();
        int hasil = calc.tambah(5, 3);
        System.out.println("Hasil penjumlahan: " + hasil);

        Student std = new Student("Andi", 20);
        System.out.println("Mahasiswa: " + std.getName() + " (" + std.getAge() + " tahun)");

        boolean valid = Validator.isValidName(std.getName());
        System.out.println("Validasi nama: " + valid);
    }
}
