// Interface (Pertemuan 10): kontrak semua jenis diskon.
// Pesanan hanya tahu "Diskon", bukan jenis konkretnya.
public interface Diskon {
    double hitungDiskon(double subtotal); // nominal potongan dari subtotal

    String getNama();
}
