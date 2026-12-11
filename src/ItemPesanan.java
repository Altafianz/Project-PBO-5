// Satu baris pesanan: salinan menu (dengan atribut pilihan konsumen) + jumlah.
public class ItemPesanan {
    private Menu menu;
    private int jumlah;

    public ItemPesanan(Menu menu, int jumlah) {
        this.menu = menu;
        this.jumlah = jumlah;
    }

    public Menu getMenu() {
        return menu;
    }

    public int getJumlah() {
        return jumlah;
    }

    public double getHargaSatuan() {
        // Dynamic method dispatch (Pertemuan 7): yang dijalankan hitungHarga() milik
        // class sebenarnya (MakananBerat, MinumanCoffee, dst).
        return menu.hitungHarga();
    }

    public double getSubtotal() {
        return getHargaSatuan() * jumlah;
    }
}
