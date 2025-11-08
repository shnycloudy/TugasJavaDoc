/**
 * Kelas NilaiMahasiswa digunakan untuk menghitung nilai akhir
 * berdasarkan bobot nilai tugas, UTS, dan UAS.
 * <p>
 * Program ini juga menentukan status kelulusan mahasiswa
 * berdasarkan nilai akhir minimal.
 * </p>
 *
 * <p>Contoh ini digunakan untuk latihan dokumentasi JavaDoc
 * pada program dengan logika kondisi dan perhitungan sederhana.</p>
 *
 * @author Hilwa
 * @version 1.0
 * @since 2025-11-08
 */
public class NilaiMahasiswa {
    private String nama;
    private double nilaiTugas;
    private double nilaiUTS;
    private double nilaiUAS;

    /**
     * Membuat objek NilaiMahasiswa baru dengan nama dan nilai komponen.
     *
     * @param nama nama mahasiswa
     * @param nilaiTugas nilai tugas (0–100)
     * @param nilaiUTS nilai UTS (0–100)
     * @param nilaiUAS nilai UAS (0–100)
     * @throws IllegalArgumentException jika ada nilai di luar rentang 0–100
     */
    public NilaiMahasiswa(String nama, double nilaiTugas, double nilaiUTS, double nilaiUAS) {
        if (nilaiTugas < 0 || nilaiUTS < 0 || nilaiUAS < 0 ||
            nilaiTugas > 100 || nilaiUTS > 100 || nilaiUAS > 100) {
            throw new IllegalArgumentException("Semua nilai harus antara 0 dan 100");
        }

        this.nama = nama;
        this.nilaiTugas = nilaiTugas;
        this.nilaiUTS = nilaiUTS;
        this.nilaiUAS = nilaiUAS;
    }

    /**
     * Menghitung nilai akhir mahasiswa berdasarkan bobot:
     * 30% tugas, 30% UTS, dan 40% UAS.
     *
     * @return nilai akhir mahasiswa (0–100)
     */
    public double hitungNilaiAkhir() {
        return (0.3 * nilaiTugas) + (0.3 * nilaiUTS) + (0.4 * nilaiUAS);
    }

    /**
     * Menentukan apakah mahasiswa dinyatakan lulus atau tidak.
     * Syarat lulus: nilai akhir minimal 60.
     *
     * @return true jika lulus, false jika tidak lulus
     */
    public boolean isLulus() {
        return hitungNilaiAkhir() >= 60;
    }

    /**
     * Menampilkan informasi nilai mahasiswa dan status kelulusannya.
     */
    public void tampilkanInfo() {
        System.out.println("Nama         : " + nama);
        System.out.println("Nilai Akhir  : " + hitungNilaiAkhir());
        System.out.println("Status       : " + (isLulus() ? "Lulus" : "Tidak Lulus"));
    }
}
