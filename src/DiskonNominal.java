public class DiskonNominal implements Diskon {
    private int nominal;

    public DiskonNominal(int nominal) {
        if (nominal < 0) {
            throw new DataTidakValidException("Nominal diskon tidak boleh negatif.");
        }
        this.nominal = nominal;
    }

    @Override
    public double hitungDiskon(double subtotal) {
        // potongan tidak boleh melebihi subtotal
        return Math.min(nominal, subtotal);
    }

    @Override
    public String getNama() {
        return "Potongan Rp" + nominal;
    }
}
