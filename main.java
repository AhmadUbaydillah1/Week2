import base.elektronik;
import base.makanan;

public class main {

    public static void main(String[] args) {
        elektronik e = new elektronik("Mesin Cuci", 1000000, 1, 1);

        e.setGaransi(12);
        e.tampilData();

        System.out.println("-----------------------------");

        makanan m = new makanan("sate", 5000, 10, 5);

        m.setExpired(6);
        m.tampilData();

    }
}