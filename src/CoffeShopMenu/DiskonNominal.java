package CoffeShopMenu;

public class DiskonNominal implements Diskon {
    private final double nominal;

    public DiskonNominal(double nominal) {
        this.nominal = nominal;
    }

    @Override
    public double hitungDiskon(double subtotal) {
        return Math.min(nominal, subtotal);
    }

    @Override
    public String getNama() {
        return "Potongan Rp" + nominal;
    }
}
