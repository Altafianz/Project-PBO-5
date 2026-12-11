// Subclass abstrak dari Menu (Pertemuan 5): atribut milik semua makanan.
public abstract class Makanan extends Menu {
    public static final String[] PILIHAN_PORSI = {"Kecil", "Sedang", "Besar"};
    public static final double[] BIAYA_PORSI = {0, 3000, 6000};

    private String kategoriRasa; // atribut tetap menu (bukan pilihan konsumen)
    private String porsi;        // dipilih konsumen saat memesan

    public Makanan(String namaMenu, double harga, String kategoriRasa, String porsi) {
        super(namaMenu, harga);
        this.kategoriRasa = kategoriRasa;
        setPorsi(porsi);
    }

    public String getKategoriRasa() {
        return kategoriRasa;
    }

    public void setKategoriRasa(String kategoriRasa) {
        this.kategoriRasa = kategoriRasa;
    }

    public String getPorsi() {
        return porsi;
    }

    public void setPorsi(String porsi) {
        if (!adaDalam(PILIHAN_PORSI, porsi)) {
            throw new DataTidakValidException("Porsi tidak valid: " + porsi);
        }
        this.porsi = porsi;
    }

    @Override
    public double hitungHarga() {
        return getHarga() + cariBiaya(PILIHAN_PORSI, BIAYA_PORSI, porsi);
    }

    @Override
    public String getKeterangan() {
        return super.getKeterangan() + " | Rasa: " + kategoriRasa + " | Porsi: " + porsi;
    }
}
