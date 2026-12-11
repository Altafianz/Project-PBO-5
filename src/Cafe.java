import java.util.ArrayList;

// Pusat data & logika bisnis cafe (tanpa Scanner/println supaya bisa dipakai console maupun GUI).
// Relasi: AGGREGATION - Cafe menyimpan Menu dan Pesanan, tetapi objek-objek itu bisa ada sendiri.
public class Cafe {
    private ArrayList<Makanan> daftarMakanan = new ArrayList<>();
    private ArrayList<Minuman> daftarMinuman = new ArrayList<>();
    private ArrayList<Pesanan> daftarPesanan = new ArrayList<>();
    private ArrayList<Diskon> pilihanDiskon = new ArrayList<>();

    public Cafe() {
        pilihanDiskon.add(new TanpaDiskon());
        pilihanDiskon.add(new DiskonPersen(10));
        pilihanDiskon.add(new DiskonNominal(5000));
    }

    // ---------- MENU ----------

    public void tambahMakanan(Makanan makanan) {
        cekNamaBelumAda(makanan.getNamaMenu());
        daftarMakanan.add(makanan);
    }

    public void tambahMinuman(Minuman minuman) {
        cekNamaBelumAda(minuman.getNamaMenu());
        daftarMinuman.add(minuman);
    }

    private void cekNamaBelumAda(String nama) {
        for (Menu m : daftarMakanan) {
            if (m.getNamaMenu().equalsIgnoreCase(nama)) {
                throw new DataTidakValidException("Menu '" + nama + "' sudah ada.");
            }
        }
        for (Menu m : daftarMinuman) {
            if (m.getNamaMenu().equalsIgnoreCase(nama)) {
                throw new DataTidakValidException("Menu '" + nama + "' sudah ada.");
            }
        }
    }

    // nomor dimulai dari 1 (sesuai tampilan daftar)
    public Makanan getMakanan(int nomor) {
        if (nomor < 1 || nomor > daftarMakanan.size()) {
            throw new MenuTidakDitemukanException("Makanan nomor " + nomor + " tidak ada.");
        }
        return daftarMakanan.get(nomor - 1);
    }

    public Minuman getMinuman(int nomor) {
        if (nomor < 1 || nomor > daftarMinuman.size()) {
            throw new MenuTidakDitemukanException("Minuman nomor " + nomor + " tidak ada.");
        }
        return daftarMinuman.get(nomor - 1);
    }

    public void hapusMakanan(int nomor) {
        daftarMakanan.remove(getMakanan(nomor));
    }

    public void hapusMinuman(int nomor) {
        daftarMinuman.remove(getMinuman(nomor));
    }

    public ArrayList<Makanan> getDaftarMakanan() {
        return new ArrayList<>(daftarMakanan);
    }

    public ArrayList<Minuman> getDaftarMinuman() {
        return new ArrayList<>(daftarMinuman);
    }

    // ---------- DISKON ----------

    public ArrayList<Diskon> getPilihanDiskon() {
        return new ArrayList<>(pilihanDiskon);
    }

    // ---------- PESANAN ----------

    public Pesanan buatPesanan(String namaPemesan) {
        String kode = "P" + (daftarPesanan.size() + 1);
        return new Pesanan(kode, namaPemesan);
    }

    public void simpanPesanan(Pesanan pesanan) {
        if (pesanan.isKosong()) {
            throw new DataTidakValidException("Pesanan kosong tidak bisa disimpan.");
        }
        daftarPesanan.add(pesanan);
    }

    public ArrayList<Pesanan> getDaftarPesanan() {
        return new ArrayList<>(daftarPesanan);
    }

    public ArrayList<Pesanan> getPesananByNama(String nama) {
        ArrayList<Pesanan> hasil = new ArrayList<>();
        for (Pesanan p : daftarPesanan) {
            if (p.getNamaPemesan().equalsIgnoreCase(nama)) {
                hasil.add(p);
            }
        }
        return hasil;
    }

    public double getTotalPendapatan() {
        double total = 0;
        for (Pesanan p : daftarPesanan) {
            total += p.getTotal();
        }
        return total;
    }
}
