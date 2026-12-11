import java.util.ArrayList;

// Satu pesanan milik satu konsumen.
// Relasi: COMPOSITION dengan ItemPesanan (item dibuat & dimiliki pesanan),
//         ASSOCIATION/AGGREGATION dengan Diskon (diskon ada di luar pesanan, hanya dipakai).
public class Pesanan {
    public static final double PAJAK = 0.10; // konstanta (final, Pertemuan 6)

    private String kodePesanan;
    private String namaPemesan;
    private ArrayList<ItemPesanan> daftarItem = new ArrayList<>();
    private Diskon diskon = new TanpaDiskon(); // bergantung pada interface, bukan class konkret

    public Pesanan(String kodePesanan, String namaPemesan) {
        this.kodePesanan = kodePesanan;
        this.namaPemesan = namaPemesan;
    }

    public String getKodePesanan() {
        return kodePesanan;
    }

    public String getNamaPemesan() {
        return namaPemesan;
    }

    public ArrayList<ItemPesanan> getDaftarItem() {
        return new ArrayList<>(daftarItem); // salinan, supaya list asli tidak bisa diubah dari luar
    }

    public boolean isKosong() {
        return daftarItem.isEmpty();
    }

    public void tambahItem(Menu menu, int jumlah) {
        if (menu == null) {
            throw new DataTidakValidException("Menu tidak boleh kosong.");
        }
        if (jumlah <= 0) {
            throw new DataTidakValidException("Jumlah harus lebih dari 0.");
        }
        daftarItem.add(new ItemPesanan(menu, jumlah));
    }

    public Diskon getDiskon() {
        return diskon;
    }

    public void setDiskon(Diskon diskon) {
        if (diskon == null) {
            throw new DataTidakValidException("Diskon tidak boleh kosong.");
        }
        this.diskon = diskon;
    }

    public double getSubtotal() {
        double total = 0;
        for (ItemPesanan item : daftarItem) {
            total += item.getSubtotal();
        }
        return total;
    }

    public double getNilaiDiskon() {
        return diskon.hitungDiskon(getSubtotal());
    }

    public double getPajak() {
        return (getSubtotal() - getNilaiDiskon()) * PAJAK;
    }

    public double getTotal() {
        return getSubtotal() - getNilaiDiskon() + getPajak();
    }
}
