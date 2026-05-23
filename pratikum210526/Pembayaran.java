/*
 * Nama: Aryaeko Fathan Maryel
 * Nim : 2501082016
 */
package pratikum210526;

/**
 *
 * @author LENOVO
 */
public abstract class Pembayaran {
    protected double jumlahBayar;
    protected String idTransaksi;

    public Pembayaran() {
    }

    public Pembayaran(double jumlahBayar, String idTransaksi) {
        this.jumlahBayar = jumlahBayar;
        this.idTransaksi = idTransaksi;
    }

    public double getJumlahBayar() {
        return jumlahBayar;
    }

    public void setJumlahBayar(double jumlahBayar) {
        this.jumlahBayar = jumlahBayar;
    }

    public String getIdTransaksi() {
        return idTransaksi;
    }

    public void setIdTransaksi(String idTransaksi) {
        this.idTransaksi = idTransaksi;
    }
    
    //konsep polymorphism
    //abstract method
    
    public abstract void prosesPembayaran();
    
}
