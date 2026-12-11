package CoffeShopMenu;

public abstract class Minuman extends Menu {
    private Ukuran ukuran;
    private Penyajian jenisPenyajian;

    public Minuman(String namaMenu, double harga, Ukuran ukuran, Penyajian jenisPenyajian) {
        super(namaMenu, harga);
        this.ukuran = ukuran;
        this.jenisPenyajian = jenisPenyajian;
    }

    public Penyajian getJenisPenyajian() {
        return jenisPenyajian;
    }

    public Ukuran getUkuran() {
        return ukuran;
    }

    public void setJenisPenyajian(Penyajian jenisPenyajian) {
        this.jenisPenyajian = jenisPenyajian;
    }

    public void setUkuran(Ukuran ukuran) {
        this.ukuran = ukuran;
    }

    @Override
    public String getKeterangan() {
        return getNamaMenu() + " | Harga: " + getHarga()
                + " | Ukuran: " + ukuran + " | Penyajian: " + jenisPenyajian;
    }
}
