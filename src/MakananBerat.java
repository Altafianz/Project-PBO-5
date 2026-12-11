public class MakananBerat extends Makanan {
    public static final String[] PILIHAN_PEDAS = {"Tidak pedas", "Sedang", "Pedas"};
    public static final double[] BIAYA_PEDAS = {0, 1000, 2000};

    public static final String[] PILIHAN_LAUK =
            {"Tidak ada", "Telur", "Tahu & tempe", "Bakso & sosis", "Ayam", "Ikan", "Daging"};
    public static final double[] BIAYA_LAUK = {0, 2000, 2500, 4000, 5000, 6000, 8000};

    private String tingkatPedas;
    private String jenisLauk;

    public MakananBerat(String namaMenu, double harga, String kategoriRasa, String porsi,
                        String tingkatPedas, String jenisLauk) {
        super(namaMenu, harga, kategoriRasa, porsi);
        setTingkatPedas(tingkatPedas);
        setJenisLauk(jenisLauk);
    }

    public String getTingkatPedas() {
        return tingkatPedas;
    }

    public void setTingkatPedas(String tingkatPedas) {
        if (!adaDalam(PILIHAN_PEDAS, tingkatPedas)) {
            throw new DataTidakValidException("Tingkat pedas tidak valid: " + tingkatPedas);
        }
        this.tingkatPedas = tingkatPedas;
    }

    public String getJenisLauk() {
        return jenisLauk;
    }

    public void setJenisLauk(String jenisLauk) {
        if (!adaDalam(PILIHAN_LAUK, jenisLauk)) {
            throw new DataTidakValidException("Jenis lauk tidak valid: " + jenisLauk);
        }
        this.jenisLauk = jenisLauk;
    }

    @Override
    public Menu salin() {
        return new MakananBerat(getNamaMenu(), getHarga(), getKategoriRasa(), getPorsi(),
                tingkatPedas, jenisLauk);
    }

    @Override
    public double hitungHarga() {
        return super.hitungHarga()
                + cariBiaya(PILIHAN_PEDAS, BIAYA_PEDAS, tingkatPedas)
                + cariBiaya(PILIHAN_LAUK, BIAYA_LAUK, jenisLauk);
    }

    @Override
    public String getKeterangan() {
        return super.getKeterangan() + " | Pedas: " + tingkatPedas + " | Lauk: " + jenisLauk;
    }
}
