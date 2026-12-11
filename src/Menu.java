// Abstract class (Pertemuan 9): induk semua menu. Tidak bisa dibuat objeknya langsung.
// Menu di katalog berfungsi sebagai TEMPLATE: nama + harga dasar + atribut default.
public abstract class Menu {
    private String namaMenu;
    private double harga; // harga dasar, sebelum ditambah biaya atribut

    public Menu(String namaMenu, double harga) {
        this.namaMenu = namaMenu;
        setHarga(harga); // pakai setter supaya divalidasi
    }

    public String getNamaMenu() {
        return namaMenu;
    }

    public void setNamaMenu(String namaMenu) {
        this.namaMenu = namaMenu;
    }

    public double getHarga() {
        return harga;
    }

    // final (Pertemuan 6): aturan validasi harga tidak boleh diubah subclass
    public final void setHarga(double harga) {
        if (harga < 0) {
            throw new DataTidakValidException("Harga tidak boleh negatif: " + harga);
        }
        this.harga = harga;
    }

    // Abstract method (Pertemuan 9): wajib di-override tiap subclass konkret
    public abstract Menu salin();          // salinan menu untuk dipesan konsumen
    public abstract double hitungHarga();  // harga akhir = harga dasar + biaya atribut

    public String getKeterangan() {
        return namaMenu + " | Harga: Rp" + Math.round(hitungHarga());
    }

    // ---- method bantu untuk atribut pilihan (array pilihan + array biaya) ----

    protected static boolean adaDalam(String[] pilihan, String nilai) {
        for (int i = 0; i < pilihan.length; i++) {
            if (pilihan[i].equals(nilai)) {
                return true;
            }
        }
        return false;
    }

    protected static double cariBiaya(String[] pilihan, double[] biaya, String nilai) {
        for (int i = 0; i < pilihan.length; i++) {
            if (pilihan[i].equals(nilai)) {
                return biaya[i];
            }
        }
        return 0;
    }
}
