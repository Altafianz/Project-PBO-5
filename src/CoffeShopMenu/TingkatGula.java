package CoffeShopMenu;

public enum TingkatGula {
    NON("Tanpa gula"),
    LESS("Sedikit gula"),
    NORMAL("Gula normal");

    private final String label;

    TingkatGula(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}
