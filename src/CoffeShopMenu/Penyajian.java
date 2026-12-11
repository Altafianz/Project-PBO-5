package CoffeShopMenu;

public enum Penyajian {
    PANAS("Panas"),
    DINGIN("Dingin");

    private final String label;

    Penyajian(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}
