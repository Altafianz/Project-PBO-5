package CoffeShopMenu;

/**
 * Kontrak untuk semua jenis diskon pada pesanan.
 */
public interface Diskon {
    /**
     * @return nominal potongan harga dari subtotal
     */
    double hitungDiskon(double subtotal);

    String getNama();
}
