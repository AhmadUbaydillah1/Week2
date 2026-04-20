package toko;

import base.produk; //immport class produk dari package elektronik

//package: elektronik (berbeda) - subclass dari produk
class pemasukan extends produk {
    //
    private double totalPemasukan;

    public pemasukan (String nama, double harga, int stock, String kategori) {
        super(nama, harga, stock, kategori);
        this.totalPemasukan = 0;
    }
    
    void tambahPemasukan (int jumlah) {
        if (jumlah <= stock) {
            totalPemasukan += jumlah + harga ; //protected - boleh, karena pemasukan
            stock -= jumlah; //public - boleh
        } else {
            System.out.println("Stock tidak cukup");
        }
    }
}