/**
 * Kelas Validator digunakan untuk melakukan validasi input sederhana.
 */
public class Validator {

    /**
     * Memeriksa apakah nama valid (tidak kosong dan minimal 3 karakter).
     * @param name nama yang akan divalidasi
     * @return true jika nama valid, false jika tidak
     */
    public static boolean isValidName(String name) {
        return name != null && name.length() >= 3;
    }
}
