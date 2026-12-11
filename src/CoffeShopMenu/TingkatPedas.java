package CoffeShopMenu;

public enum TingkatPedas {
    TIDAK("Tidak pedas"),
    SEDANG("Sedang"),
    PEDAS("Pedas");

    private final String label;

    TingkatPedas(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}
