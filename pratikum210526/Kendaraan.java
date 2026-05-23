/*
 * Nama: Aryaeko Fathan Maryel
 * Nim : 2501082016
 */
package pratikum210526;

/**
 *
 * @author LENOVO
 */
public abstract class Kendaraan {

    protected String noPolisi;

    public Kendaraan(String noPolisi) {
        this.noPolisi = noPolisi;
    }

    public String getNoPolisi() {
        return noPolisi;
    }

    public void setNoPolisi(String noPolisi) {
        this.noPolisi = noPolisi;
    }

    // abstract method
    public abstract void hitungBiayaRental();

}