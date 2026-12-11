package CoffeShopMenu;

public class TanpaDiskon implements Diskon {
    @Override
    public double hitungDiskon(double subtotal) {
        return 0;
    }

    @Override
    public String getNama() {
        return "Tanpa diskon";
    }
}
