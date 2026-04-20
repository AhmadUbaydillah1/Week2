package base;

public class elektronik extends produk {
    private int masaGaransi;

    public elektronik(String nama, double harga, int stock, int masaGaransi) {
        super(nama, harga, stock);
        this.masaGaransi = masaGaransi;
    }

    public void tampilData() {
        super.tampilkanInfo();
        System.out.println("Masa Garansi: " + masaGaransi);
    }

    public void setGaransi(int masaGaransi) {
        this.masaGaransi = masaGaransi;
    }

}
