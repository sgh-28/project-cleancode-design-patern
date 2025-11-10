/**
 * Kelas Student merepresentasikan data mahasiswa.
 * Kelas ini menerapkan prinsip enkapsulasi untuk menjaga integritas data.
 */
public class Student {
    private String name;
    private int age;

    /**
     * Konstruktor untuk membuat objek Student.
     * @param name nama mahasiswa
     * @param age usia mahasiswa
     */
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    /**
     * Mengambil nama mahasiswa.
     * @return nama mahasiswa
     */
    public String getName() {
        return name;
    }

    /**
     * Mengambil usia mahasiswa.
     * @return usia mahasiswa
     */
    public int getAge() {
        return age;
    }
}
