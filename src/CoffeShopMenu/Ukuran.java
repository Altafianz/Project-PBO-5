package CoffeShopMenu;

public enum Ukuran {
    XS("Extra Small"),
    S("Small"),
    L("Large");

    private final String label;

    Ukuran(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}
