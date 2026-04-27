package base;

public class makanan extends produk {
    private int expired;
    private String kategori;

    public makanan(String nama, double harga, int stock, int expired, String kategori) {
        super(nama, harga, stock);
        this.expired = expired;
        this.kategori = kategori;
    }

    public void tampilData() {
        super.tampilkanInfo();
        System.out.println("Expired: " + expired);
    }

    public void setExpired(int expired) {
        this.expired = expired;
    }

    public String getKategori() {
        return kategori;
    }
    //Override
    @Override
    public void tampilkanInfo() {
        System.out.println("[MAKANAN]");
        super.tampilkanInfo();
        System.out.println("Expired: " + expired);
        System.out.println("Kategori: " + kategori);
        System.out.println("-----------------------------");
    }

    //Overloading
    //versi 1 - diskon otomatis jikaa beli >= 10
    public double hitungDiskon(int jumlahbeli) {
        if (jumlahbeli >= 10) return hitungTotalHarga(jumlahbeli) * 0.05;
        return 0;
    }

    //versi 2 - diskon dengan presesntase custom
    public double hitungDiskon(int jumlahbeli, double persenDiskon) {
        return hitungTotalHarga(jumlahbeli) * (persenDiskon / 100);
    }

    public double hitungHargaSetelahDiskon(int jumlahbeli) {
        return hitungTotalHarga(jumlahbeli) - hitungDiskon(jumlahbeli);
    }
}
