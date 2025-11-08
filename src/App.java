/**
 * Kelas utama untuk menjalankan program perhitungan nilai mahasiswa.
 *
 * <p>Program ini menggunakan kelas {@link NilaiMahasiswa} untuk menghitung
 * nilai akhir dan menentukan status kelulusan.</p>
 *
 * @author Hilwa
 * @version 1.0
 * @since 2025-11-08
 */
public class App {

    /**
     * Metode utama untuk menjalankan program.
     *
     * @param args argumen baris perintah (tidak digunakan)
     */
    public static void main(String[] args) {
        NilaiMahasiswa mhs1 = new NilaiMahasiswa("Hilwa", 80, 75, 90);
        NilaiMahasiswa mhs2 = new NilaiMahasiswa("Dina", 60, 65, 58);

        System.out.println("=== DATA MAHASISWA ===");
        mhs1.tampilkanInfo();
        System.out.println();
        mhs2.tampilkanInfo();
    }
}
