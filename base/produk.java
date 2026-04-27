package base;

public class produk {
    
    //Atribut
    private String nama;
    private  double harga;
    private int stock;


    public produk(String nama, double harga, int stock) {
        this.nama = nama;
        this.harga = harga;
        this.stock = stock;
    }

    public String getNama(){
        return nama;
    }

    public Double getHarga(){
        return harga;
    }

    public int getStock(){
        return stock;
    }

    public void setHarga(double harga){
        this.harga = harga;
    }

    public void setStock(int stock){
        this.stock = stock;
    }

    public void kurangiStok(int jumlah) {
        if (jumlah >= stock) {
            System.out.println("melebihi stok" + stock);
        } else {
            stock = stock - jumlah;
        }
    }
    public double hitungTotalHarga(int jumlah) {
        return harga * jumlah;
    }  
    
    public void beli(int jumlahbeli) {
        if (jumlahbeli <= 0) {
            System.out.println("Jumlah beli harus lebih dari 0");
        }
        if (jumlahbeli > stock) {
            System.out.println("stok" + nama + "tidak cukup tersisa" + stock);
            return;
        }
        stock -= jumlahbeli;

    }
    public void tampilkanInfo() {
        System.out.println("produk\t: " + nama);
        System.out.println("harga\t: " + harga);
        System.out.println("stock\t: " + stock);
        System.out.println("---------------------");
    }
}
