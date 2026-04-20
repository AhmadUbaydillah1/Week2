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
        
    public void tampilkanInfo() {
        System.out.println("produk\t: " + nama);
        System.out.println("harga\t: " + harga);
        System.out.println("stock\t: " + stock);
        System.out.println("----------");
    }
}
