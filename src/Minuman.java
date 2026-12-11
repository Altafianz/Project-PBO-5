// Subclass abstrak dari Menu: atribut milik semua minuman.
public abstract class Minuman extends Menu {
    public static final String[] PILIHAN_UKURAN = {"Extra Small", "Small", "Medium", "Large"};
    public static final double[] BIAYA_UKURAN = {0, 2000, 4000, 6000};

    public static final String[] PILIHAN_PENYAJIAN = {"Panas", "Dingin"};
    public static final double[] BIAYA_PENYAJIAN = {0, 2000};

    private String ukuran;
    private String penyajian;

    public Minuman(String namaMenu, double harga, String ukuran, String penyajian) {
        super(namaMenu, harga);
        setUkuran(ukuran);
        setPenyajian(penyajian);
    }

    public String getUkuran() {
        return ukuran;
    }

    public void setUkuran(String ukuran) {
        if (!adaDalam(PILIHAN_UKURAN, ukuran)) {
            throw new DataTidakValidException("Ukuran tidak valid: " + ukuran);
        }
        this.ukuran = ukuran;
    }

    public String getPenyajian() {
        return penyajian;
    }

    public void setPenyajian(String penyajian) {
        if (!adaDalam(PILIHAN_PENYAJIAN, penyajian)) {
            throw new DataTidakValidException("Penyajian tidak valid: " + penyajian);
        }
        this.penyajian = penyajian;
    }

    @Override
    public double hitungHarga() {
        return getHarga()
                + cariBiaya(PILIHAN_UKURAN, BIAYA_UKURAN, ukuran)
                + cariBiaya(PILIHAN_PENYAJIAN, BIAYA_PENYAJIAN, penyajian);
    }

    @Override
    public String getKeterangan() {
        return super.getKeterangan() + " | Ukuran: " + ukuran + " | Penyajian: " + penyajian;
    }
}
