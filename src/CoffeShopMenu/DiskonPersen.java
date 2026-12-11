package CoffeShopMenu;

public class DiskonPersen implements Diskon {
    private final double persen;

    public DiskonPersen(double persen) {
        this.persen = persen;
    }

    @Override
    public double hitungDiskon(double subtotal) {
        return subtotal * persen / 100;
    }

    @Override
    public String getNama() {
        return "Diskon " + persen + "%";
    }
}
