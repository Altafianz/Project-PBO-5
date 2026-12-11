public class DiskonPersen implements Diskon {
    private int persen;

    public DiskonPersen(int persen) {
        if (persen < 0 || persen > 100) {
            throw new DataTidakValidException("Persen diskon harus 0 - 100.");
        }
        this.persen = persen;
    }

    @Override
    public double hitungDiskon(double subtotal) {
        return subtotal * persen / 100;
    }

    @Override
    public String getNama() {
        return "Diskon " + persen + "%";
    }
}
