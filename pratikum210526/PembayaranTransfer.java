/*
 * Nama: Aryaeko Fathan Maryel
 * Nim : 2501082016
 */
package pratikum210526;

/**
 *
 * @author LENOVO
 */
public class PembayaranTransfer extends Pembayaran {
    private String namaBank;

    public PembayaranTransfer(String namaBank, double jumlahBayar, String idTransaksi) {
        super(jumlahBayar, idTransaksi);
        this.namaBank = namaBank;
    }

    public String getNamaBank() {
        return namaBank;
    }

    public void setNamaBank(String namaBank) {
        this.namaBank = namaBank;
    }

    @Override
    public void prosesPembayaran() {
      System.out.println("proses pembayaran secara transfer");
       System.out.println("Bank: "+namaBank);
        System.out.println("Id transaksi: "+idTransaksi);
         System.out.println("Jumlah Bayar:Rp. "+jumlahBayar);
      
    }
    
    
}
