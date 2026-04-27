package base;

public class elektronik extends produk {
    private int masaGaransi;
    private String merk;
    private static final double PPN = 0.11;

    public elektronik(String nama, String merk, double harga, int stock, int masaGaransi) {
        super(nama, harga, stock);
        this.masaGaransi = masaGaransi;
        this.merk = merk;
    }

    public void tampilData() {
        super.tampilkanInfo();
        System.out.println("Masa Garansi: " + masaGaransi);
    }

    public String getMerk() {
        return merk;
    }
    
    public void setGaransi(int masaGaransi) {
        this.masaGaransi = masaGaransi;
    }
    //override method
    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Masa Garansi: " + masaGaransi);
    }

    public double hitungPajak(int jumlahbeli) {
        return  hitungTotalHarga(jumlahbeli) * PPN;
    }

    //Versi 2
    public double hitungPajak(int jumlahbeli, double persenPajak) {
        return hitungTotalHarga(jumlahbeli) * (persenPajak / 100);
    }

    public double hitungHargaSetelahPajak(int jumlahbeli) {
        return hitungTotalHarga(jumlahbeli) + hitungPajak(jumlahbeli);
    }

}