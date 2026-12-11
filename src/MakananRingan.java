public class MakananRingan extends Makanan {
    public static final String[] PILIHAN_TOPPING =
            {"Tanpa topping", "Kacang", "Cokelat", "Keju", "Oreo", "Cokelat keju"};
    public static final double[] BIAYA_TOPPING = {0, 2000, 2500, 3000, 3500, 5000};

    private String topping;

    public MakananRingan(String namaMenu, double harga, String kategoriRasa, String porsi,
                         String topping) {
        super(namaMenu, harga, kategoriRasa, porsi);
        setTopping(topping);
    }

    public String getTopping() {
        return topping;
    }

    public void setTopping(String topping) {
        if (!adaDalam(PILIHAN_TOPPING, topping)) {
            throw new DataTidakValidException("Topping tidak valid: " + topping);
        }
        this.topping = topping;
    }

    @Override
    public Menu salin() {
        return new MakananRingan(getNamaMenu(), getHarga(), getKategoriRasa(), getPorsi(), topping);
    }

    @Override
    public double hitungHarga() {
        return super.hitungHarga() + cariBiaya(PILIHAN_TOPPING, BIAYA_TOPPING, topping);
    }

    @Override
    public String getKeterangan() {
        return super.getKeterangan() + " | Topping: " + topping;
    }
}
