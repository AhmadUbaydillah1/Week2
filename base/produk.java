package base;

public class produk {
    
    //Atribut
    private String nama;
    String kategori;
    protected double harga;
    public int stock;


    public produk(String nama, double harga, int stock, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.stock = stock;
        this.kategori = kategori;
    }

    public void tampilkanInfo() {
        System.out.println("produk: " + nama);
        System.out.println("produk: " + kategori);
        System.out.println("produk: " + harga);
        System.out.println("produk: " + stock);
        System.out.println("----------");
    }
}
