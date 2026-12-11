public class MinumanCoffee extends Minuman {
    public static final String[] PILIHAN_GULA = {"Tanpa gula", "Sedikit gula", "Gula normal"};

    private String tingkatGula;

    public MinumanCoffee(String namaMenu, double harga, String ukuran, String penyajian,
                         String tingkatGula) {
        super(namaMenu, harga, ukuran, penyajian);
        setTingkatGula(tingkatGula);
    }

    public String getTingkatGula() {
        return tingkatGula;
    }

    public void setTingkatGula(String tingkatGula) {
        if (!adaDalam(PILIHAN_GULA, tingkatGula)) {
            throw new DataTidakValidException("Tingkat gula tidak valid: " + tingkatGula);
        }
        this.tingkatGula = tingkatGula;
    }

    @Override
    public Menu salin() {
        return new MinumanCoffee(getNamaMenu(), getHarga(), getUkuran(), getPenyajian(), tingkatGula);
    }

    // Tingkat gula tidak mengubah harga, jadi hitungHarga() cukup memakai versi Minuman.

    @Override
    public String getKeterangan() {
        return super.getKeterangan() + " | Gula: " + tingkatGula;
    }
}
