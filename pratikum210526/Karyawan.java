/*
 * Nama: Aryaeko Fathan Maryel
 * Nim : 2501082016
 */
package pratikum210526;

/**
 *
 * @author LENOVO
 */
public abstract class Karyawan {

    protected String nik;
    protected String nama;

    public Karyawan() {
    }
    public Karyawan(String nik, String nama) {

        this.nik = nik;
        this.nama = nama;
    }
    public String getNik() {
        return nik;
    }
    public void setNik(String nik) {
        this.nik = nik;
    }
    public String getNama() {
        return nama;
    }
    public void setNama(String nama) {
        this.nama = nama;
    }

    // abstract method
    public abstract void hitungGaji();

}
