import base.elektronik;
import base.makanan;

public class main {

    public static void main(String[] args) {
        
        elektronik laptop = new elektronik("Laptop", "Asus", 8500000, 5, 24);
        elektronik hp = new elektronik("Hp", "Iphone", 3000000, 10, 12);
        makanan indomie = new makanan("Indomie", 3000, 100, 2030, "Makanan Ringan");
        makanan roti = new makanan("Sari Roti", 4000, 500, 2030, "Makanan Pokok");

        //overrriding - Satu nama untuk semua
        System.out.println("=====Daftar Produk=====");
        laptop.tampilkanInfo();//elektronik - override
        hp.tampilkanInfo();//elektronik - override
        indomie.tampilkanInfo();//makanan - override
        roti.tampilkanInfo();//makanan - override

        //overloading - HitungPajak()
        System.out.println("=====Rincikan Pajak Elektronik=====");

        //versi 1 - pajak standart
        double pajakLaptop = laptop.hitungPajak(1);
        double totalLaptop = laptop.hitungHargaSetelahPajak(1);
        System.out.println("Laptop x1  (PPN Standar 11%) ");
        System.out.println("subtotal : Rp" + laptop.hitungTotalHarga(1));
        System.out.println("pajak : Rp" + pajakLaptop);
        System.out.println("total : Rp" + totalLaptop);

        //versi 2 - pajak custom 5%
        double pajakHpCustom = hp.hitungPajak(2, 5);
        System.out.println("\nHp Iphone x2  (PPN Custom 5%) ");
        System.out.println("subtotal : Rp" + hp.hitungTotalHarga(2));
        System.out.println("pajak : Rp" + pajakHpCustom);
        System.out.println("total : Rp" + (hp.hitungTotalHarga(2) + pajakHpCustom));

        //overloading
        System.out.println("\n=====Rincikan Diskon Makanan=====");
        System.out.println("subtotal : Rp" + indomie.hitungTotalHarga(10));
        System.out.println("diskon : Rp" + indomie.hitungDiskon(10));
        System.out.println("total : Rp" + (indomie.hitungHargaSetelahDiskon(10)));

        //versi 2
        System.out.println("\nRoti x5 (Diskon Custom 15%)");
        System.out.println("subtotal : Rp" + roti.hitungTotalHarga(5));
        System.out.println("diskon : Rp" + roti.hitungDiskon(5, 15));
        System.out.println("total : Rp" + (roti.hitungTotalHarga(5) - roti.hitungDiskon(5, 15)));

        //Transaksi
        System.out.println("\n=====Transaksi Pembelian=====");
        laptop.beli(1);
        hp.beli(2);
        indomie.beli(10);
        roti.beli(5);

    }

}