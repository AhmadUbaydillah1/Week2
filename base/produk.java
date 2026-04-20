package base;

public class produk {
    
    //Atribut
    private String nama;
    private  double harga;
    private int stock;


    public produk(String nama, double harga, int stock, String kategori) {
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

    public void tampilkanInfo() {
        System.out.println("produk: " + nama);
        System.out.println("produk: " + harga);
        System.out.println("produk: " + stock);
        System.out.println("----------");
    }
}
