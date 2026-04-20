package base;

public class makanan extends produk {
    private int expired;

    public makanan(String nama, double harga, int stock, int expired) {
        super(nama, harga, stock);
        this.expired = expired;
    }

    public void tampilData() {
        super.tampilkanInfo();
        System.out.println("Expired: " + expired);
    }

    public void setExpired(int expired) {
        this.expired = expired;
    }

}
