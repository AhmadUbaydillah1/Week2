import base.produk;

public class main {

    public static void main(String[] args) {
        produk p = new produk("indomie goreng", 3500, 100);
        
        System.out.println(p.getNama());
        System.out.println(p.getHarga());
        System.out.println(p.getStock());

        p.setHarga(10000);
        System.out.println("Harga setelah diubah: " + p.getHarga());

        p.setStock(150);
        System.out.println("Stock setelah diubah: " + p.getStock());
    }
}