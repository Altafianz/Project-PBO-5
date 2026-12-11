package CoffeShopMenu;

public class MinumanCoffee extends Minuman {
    private TingkatGula gula;

    public MinumanCoffee(String nama, double harga, Ukuran ukuran, Penyajian jenisPenyajian, TingkatGula gula) {
        super(nama, harga, ukuran, jenisPenyajian);
        this.gula = gula;
    }

    public TingkatGula getGula() {
        return gula;
    }

    public void setGula(TingkatGula gula) {
        this.gula = gula;
    }

    @Override
    public String getKeterangan() {
        return super.getKeterangan() + " | Gula: " + gula;
    }
}
