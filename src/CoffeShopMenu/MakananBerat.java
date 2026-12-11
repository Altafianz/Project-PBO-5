package CoffeShopMenu;

public class MakananBerat extends Makanan {
    private TingkatPedas tingkatPedas;
    private String jenisLauk;
 
    public MakananBerat(String namaMenu, double harga, String kategoriRasa, String porsi,
                        TingkatPedas tingkatPedas, String jenisLauk) {
        super(namaMenu, harga, kategoriRasa, porsi);
        this.tingkatPedas = tingkatPedas;
        this.jenisLauk = jenisLauk;
    }
 
    public TingkatPedas getTingkatPedas() {
        return tingkatPedas;
    }
 
    public String getJenisLauk() {
        return jenisLauk;
    }
 
    public void setTingkatPedas(TingkatPedas tingkatPedas) {
        this.tingkatPedas = tingkatPedas;
    }
 
    public void setJenisLauk(String jenisLauk) {
        this.jenisLauk = jenisLauk;
    }
 
    @Override
    public String getKeterangan() {
        return super.getKeterangan() + " | Pedas: " + tingkatPedas + " | Lauk: " + jenisLauk;
    }
}
