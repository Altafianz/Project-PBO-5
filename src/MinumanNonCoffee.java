public class MinumanNonCoffee extends Minuman {
    private boolean soda; // atribut tetap menu (Lemon Soda memang bersoda)

    public MinumanNonCoffee(String namaMenu, double harga, String ukuran, String penyajian,
                            boolean soda) {
        super(namaMenu, harga, ukuran, penyajian);
        this.soda = soda;
    }

    public boolean isSoda() {
        return soda;
    }

    public void setSoda(boolean soda) {
        this.soda = soda;
    }

    @Override
    public Menu salin() {
        return new MinumanNonCoffee(getNamaMenu(), getHarga(), getUkuran(), getPenyajian(), soda);
    }

    @Override
    public String getKeterangan() {
        return super.getKeterangan() + " | Soda: " + (soda ? "ya" : "tidak");
    }
}
