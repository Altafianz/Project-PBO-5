import java.util.ArrayList;
import java.util.Scanner;

// Lapisan tampilan (console): HANYA membaca input dan mencetak output.
// Semua data & perhitungan ada di class Cafe, Pesanan, dan Menu.
public class AplikasiConsole {
    private static final String PASSWORD_ADMIN = "admin123";

    private Cafe cafe = new Cafe();
    private Scanner scanner = new Scanner(System.in);

    public AplikasiConsole() {
        dataAwal();
    }

    private void dataAwal() {
        cafe.tambahMakanan(new MakananBerat("Nasi Goreng Spesial", 28000, "Gurih",
                "Sedang", "Sedang", "Ayam"));
        cafe.tambahMakanan(new MakananRingan("Roti Bakar", 18000, "Manis",
                "Kecil", "Cokelat keju"));
        cafe.tambahMakanan(new MakananBerat("Mie Nyemek", 20000, "Pedas",
                "Sedang", "Pedas", "Bakso & sosis"));
        cafe.tambahMinuman(new MinumanCoffee("Caffe Latte", 25000, "Small",
                "Panas", "Gula normal"));
        cafe.tambahMinuman(new MinumanNonCoffee("Lemon Soda", 20000, "Large",
                "Dingin", true));
    }

    // ================== MENU LOGIN ==================

    public void jalankan() {
        System.out.println("========================================");
        System.out.println("     SELAMAT DATANG DI COFFEE SHOP      ");
        System.out.println("========================================");
        try {
            boolean berjalan = true;
            while (berjalan) {
                System.out.println("\n=== MENU LOGIN ===");
                System.out.println("1. Login sebagai Admin");
                System.out.println("2. Login sebagai Konsumen");
                System.out.println("0. Keluar");
                int pilihan = bacaInt("Pilih: ", 0, 2);

                if (pilihan == 1) {
                    loginAdmin();
                } else if (pilihan == 2) {
                    String nama = bacaTeks("Masukkan nama Anda: ");
                    System.out.println("\nSelamat datang, " + nama + "!");
                    menuKonsumen(nama);
                } else {
                    berjalan = false;
                    System.out.println("\nTerima kasih. Sampai jumpa!");
                }
            }
        } finally {
            scanner.close(); // finally: selalu dijalankan (Pertemuan 11)
        }
    }

    private void loginAdmin() {
        String password = bacaTeks("Masukkan password admin: ");
        if (password.equals(PASSWORD_ADMIN)) {
            menuAdmin();
        } else {
            System.out.println("[!] Password salah.");
        }
    }

    // ================== ADMIN ==================

    private void menuAdmin() {
        boolean berjalan = true;
        while (berjalan) {
            System.out.println("\n=== MENU ADMIN ===");
            System.out.println("1. Lihat detail menu");
            System.out.println("2. Tambah makanan");
            System.out.println("3. Tambah minuman");
            System.out.println("4. Ubah harga dasar menu");
            System.out.println("5. Hapus menu");
            System.out.println("6. Lihat semua pesanan");
            System.out.println("0. Logout");
            int pilihan = bacaInt("Pilih: ", 0, 6);

            try {
                if (pilihan == 1) {
                    tampilkanDetailMenu();
                } else if (pilihan == 2) {
                    tambahMakanan();
                } else if (pilihan == 3) {
                    tambahMinuman();
                } else if (pilihan == 4) {
                    ubahHarga();
                } else if (pilihan == 5) {
                    hapusMenu();
                } else if (pilihan == 6) {
                    lihatSemuaPesanan();
                } else {
                    berjalan = false;
                }
            } catch (DataTidakValidException e) {
                System.out.println("[!] " + e.getMessage());
            } catch (MenuTidakDitemukanException e) {
                System.out.println("[!] " + e.getMessage());
            }
        }
    }

    private void tampilkanDetailMenu() {
        System.out.println("\n--- Detail Menu (atribut default, bisa diubah konsumen) ---");
        System.out.println("MAKANAN");
        ArrayList<Makanan> makanan = cafe.getDaftarMakanan();
        for (int i = 0; i < makanan.size(); i++) {
            System.out.println((i + 1) + ". " + makanan.get(i).getKeterangan());
        }
        System.out.println("MINUMAN");
        ArrayList<Minuman> minuman = cafe.getDaftarMinuman();
        for (int i = 0; i < minuman.size(); i++) {
            System.out.println((i + 1) + ". " + minuman.get(i).getKeterangan());
        }
    }

    private void tambahMakanan() {
        String nama = bacaTeks("Nama makanan: ");
        double harga = bacaHarga("Harga dasar: ");
        String rasa = bacaTeks("Kategori rasa: ");
        System.out.println("Jenis makanan:\n1. Makanan berat\n2. Makanan ringan");
        int jenis = bacaInt("Pilih: ", 1, 2);

        // atribut pilihan konsumen diisi nilai default (pilihan pertama)
        String porsi = Makanan.PILIHAN_PORSI[0];
        if (jenis == 1) {
            cafe.tambahMakanan(new MakananBerat(nama, harga, rasa, porsi,
                    MakananBerat.PILIHAN_PEDAS[0], MakananBerat.PILIHAN_LAUK[0]));
        } else {
            cafe.tambahMakanan(new MakananRingan(nama, harga, rasa, porsi,
                    MakananRingan.PILIHAN_TOPPING[0]));
        }
        System.out.println("Makanan berhasil ditambahkan.");
    }

    private void tambahMinuman() {
        String nama = bacaTeks("Nama minuman: ");
        double harga = bacaHarga("Harga dasar: ");
        System.out.println("Jenis minuman:\n1. Coffee\n2. Non-coffee");
        int jenis = bacaInt("Pilih: ", 1, 2);

        String ukuran = Minuman.PILIHAN_UKURAN[0];
        String penyajian = Minuman.PILIHAN_PENYAJIAN[0];
        if (jenis == 1) {
            cafe.tambahMinuman(new MinumanCoffee(nama, harga, ukuran, penyajian,
                    MinumanCoffee.PILIHAN_GULA[0]));
        } else {
            boolean soda = bacaYaTidak("Bersoda?");
            cafe.tambahMinuman(new MinumanNonCoffee(nama, harga, ukuran, penyajian, soda));
        }
        System.out.println("Minuman berhasil ditambahkan.");
    }

    private void ubahHarga() {
        int jenis = pilihJenis();
        if (jenis == 1) {
            tampilkanNamaMakanan();
            Makanan m = cafe.getMakanan(bacaInt("Nomor makanan: ", 1, cafe.getDaftarMakanan().size()));
            m.setHarga(bacaHarga("Harga dasar baru: "));
        } else {
            tampilkanNamaMinuman();
            Minuman m = cafe.getMinuman(bacaInt("Nomor minuman: ", 1, cafe.getDaftarMinuman().size()));
            m.setHarga(bacaHarga("Harga dasar baru: "));
        }
        System.out.println("Harga berhasil diubah.");
    }

    private void hapusMenu() {
        int jenis = pilihJenis();
        if (jenis == 1) {
            tampilkanNamaMakanan();
            cafe.hapusMakanan(bacaInt("Nomor makanan: ", 1, cafe.getDaftarMakanan().size()));
        } else {
            tampilkanNamaMinuman();
            cafe.hapusMinuman(bacaInt("Nomor minuman: ", 1, cafe.getDaftarMinuman().size()));
        }
        System.out.println("Menu berhasil dihapus.");
    }

    private void lihatSemuaPesanan() {
        ArrayList<Pesanan> semua = cafe.getDaftarPesanan();
        if (semua.isEmpty()) {
            System.out.println("Belum ada pesanan.");
            return;
        }
        for (Pesanan p : semua) {
            cetakStruk(p);
        }
        System.out.println("Total pendapatan: " + rp(cafe.getTotalPendapatan()));
    }

    // ================== KONSUMEN ==================

    private void menuKonsumen(String nama) {
        boolean berjalan = true;
        while (berjalan) {
            System.out.println("\n=== MENU KONSUMEN ===");
            System.out.println("1. Lihat daftar menu");
            System.out.println("2. Pesan makanan/minuman");
            System.out.println("3. Lihat pesanan saya");
            System.out.println("0. Logout");
            int pilihan = bacaInt("Pilih: ", 0, 3);

            try {
                if (pilihan == 1) {
                    tampilkanNamaMakanan();
                    tampilkanNamaMinuman();
                } else if (pilihan == 2) {
                    buatPesanan(nama);
                } else if (pilihan == 3) {
                    lihatPesananSaya(nama);
                } else {
                    berjalan = false;
                }
            } catch (DataTidakValidException e) {
                System.out.println("[!] " + e.getMessage());
            } catch (MenuTidakDitemukanException e) {
                System.out.println("[!] " + e.getMessage());
            }
        }
    }

    // Alur: pilih jenis -> pilih NAMA menu -> pilih atribut -> harga muncul -> jumlah
    private void buatPesanan(String namaPemesan) {
        Pesanan pesanan = cafe.buatPesanan(namaPemesan);
        boolean memesan = true;

        while (memesan) {
            System.out.println("\n--- Tambah Item ---");
            System.out.println("1. Makanan\n2. Minuman\n0. Selesai & checkout");
            int pilihan = bacaInt("Pilih: ", 0, 2);

            try {
                Menu template = null; // upcasting: bisa menampung Makanan maupun Minuman
                if (pilihan == 1) {
                    tampilkanNamaMakanan();
                    template = cafe.getMakanan(bacaInt("Pilih nomor makanan: ", 1,
                            cafe.getDaftarMakanan().size()));
                } else if (pilihan == 2) {
                    tampilkanNamaMinuman();
                    template = cafe.getMinuman(bacaInt("Pilih nomor minuman: ", 1,
                            cafe.getDaftarMinuman().size()));
                } else {
                    memesan = false;
                }

                if (template != null) {
                    Menu salinan = template.salin(); // template di katalog tidak ikut berubah
                    pilihAtribut(salinan);
                    System.out.println("\n" + salinan.getKeterangan());
                    System.out.println("Harga satuan: " + rp(salinan.hitungHarga()));
                    int jumlah = bacaInt("Jumlah (minimal 1): ", 1, 99);
                    pesanan.tambahItem(salinan, jumlah);
                    System.out.println(salinan.getNamaMenu() + " x" + jumlah + " ditambahkan.");
                }
            } catch (DataTidakValidException e) {
                System.out.println("[!] " + e.getMessage());
            } catch (MenuTidakDitemukanException e) {
                System.out.println("[!] " + e.getMessage());
            }
        }

        if (pesanan.isKosong()) {
            System.out.println("Tidak ada item. Pesanan dibatalkan.");
            return;
        }

        pilihDiskon(pesanan);
        cafe.simpanPesanan(pesanan);
        System.out.println("\nPesanan berhasil dibuat!");
        cetakStruk(pesanan);
    }

    // Downcasting + instanceof (Pertemuan 7): pertanyaan atribut menyesuaikan tipe menu.
    // Pakai "if" berurutan (bukan else-if) karena MakananBerat juga sebuah Makanan.
    private void pilihAtribut(Menu menu) {
        if (menu instanceof Makanan) {
            Makanan makanan = (Makanan) menu;
            makanan.setPorsi(pilih("Porsi:", Makanan.PILIHAN_PORSI, Makanan.BIAYA_PORSI));
        }
        if (menu instanceof MakananBerat) {
            MakananBerat berat = (MakananBerat) menu;
            berat.setTingkatPedas(pilih("Tingkat pedas:", MakananBerat.PILIHAN_PEDAS,
                    MakananBerat.BIAYA_PEDAS));
            berat.setJenisLauk(pilih("Jenis lauk:", MakananBerat.PILIHAN_LAUK,
                    MakananBerat.BIAYA_LAUK));
        }
        if (menu instanceof MakananRingan) {
            MakananRingan ringan = (MakananRingan) menu;
            ringan.setTopping(pilih("Topping:", MakananRingan.PILIHAN_TOPPING,
                    MakananRingan.BIAYA_TOPPING));
        }
        if (menu instanceof Minuman) {
            Minuman minuman = (Minuman) menu;
            minuman.setUkuran(pilih("Ukuran:", Minuman.PILIHAN_UKURAN, Minuman.BIAYA_UKURAN));
            minuman.setPenyajian(pilih("Penyajian:", Minuman.PILIHAN_PENYAJIAN,
                    Minuman.BIAYA_PENYAJIAN));
        }
        if (menu instanceof MinumanCoffee) {
            MinumanCoffee kopi = (MinumanCoffee) menu;
            kopi.setTingkatGula(pilih("Tingkat gula:", MinumanCoffee.PILIHAN_GULA));
        }
    }

    private void pilihDiskon(Pesanan pesanan) {
        System.out.println("\n--- Pilih Diskon ---");
        ArrayList<Diskon> pilihan = cafe.getPilihanDiskon();
        for (int i = 0; i < pilihan.size(); i++) {
            System.out.println((i + 1) + ". " + pilihan.get(i).getNama());
        }
        int nomor = bacaInt("Pilih: ", 1, pilihan.size());
        pesanan.setDiskon(pilihan.get(nomor - 1));
    }

    private void lihatPesananSaya(String nama) {
        ArrayList<Pesanan> pesananSaya = cafe.getPesananByNama(nama);
        if (pesananSaya.isEmpty()) {
            System.out.println("Anda belum memiliki pesanan.");
            return;
        }
        for (Pesanan p : pesananSaya) {
            cetakStruk(p);
        }
    }

    // ================== TAMPILAN ==================

    // Konsumen hanya melihat NAMA menu (harga baru muncul setelah memilih atribut)
    private void tampilkanNamaMakanan() {
        System.out.println("--- Makanan ---");
        ArrayList<Makanan> daftar = cafe.getDaftarMakanan();
        if (daftar.isEmpty()) {
            System.out.println("(belum ada)");
        }
        for (int i = 0; i < daftar.size(); i++) {
            System.out.println((i + 1) + ". " + daftar.get(i).getNamaMenu());
        }
    }

    private void tampilkanNamaMinuman() {
        System.out.println("--- Minuman ---");
        ArrayList<Minuman> daftar = cafe.getDaftarMinuman();
        if (daftar.isEmpty()) {
            System.out.println("(belum ada)");
        }
        for (int i = 0; i < daftar.size(); i++) {
            System.out.println((i + 1) + ". " + daftar.get(i).getNamaMenu());
        }
    }

    private void cetakStruk(Pesanan pesanan) {
        System.out.println("\n=== Pesanan " + pesanan.getKodePesanan()
                + " | Pemesan: " + pesanan.getNamaPemesan() + " ===");
        ArrayList<ItemPesanan> items = pesanan.getDaftarItem();
        for (int i = 0; i < items.size(); i++) {
            ItemPesanan item = items.get(i);
            System.out.println((i + 1) + ". " + item.getMenu().getKeterangan());
            System.out.println("   x" + item.getJumlah() + " = " + rp(item.getSubtotal()));
        }
        System.out.println("Subtotal : " + rp(pesanan.getSubtotal()));
        System.out.println("Diskon   : " + rp(pesanan.getNilaiDiskon())
                + " (" + pesanan.getDiskon().getNama() + ")");
        System.out.println("Pajak    : " + rp(pesanan.getPajak()));
        System.out.println("TOTAL    : " + rp(pesanan.getTotal()));
    }

    private String rp(double nilai) {
        return "Rp" + Math.round(nilai);
    }

    // ================== INPUT ==================

    // Method overloading (Pertemuan 3 & 7): dua versi pilih(), dengan dan tanpa biaya.
    private String pilih(String judul, String[] pilihan, double[] biaya) {
        System.out.println(judul);
        for (int i = 0; i < pilihan.length; i++) {
            String tambahan = (biaya[i] > 0) ? " (+Rp" + Math.round(biaya[i]) + ")" : "";
            System.out.println((i + 1) + ". " + pilihan[i] + tambahan);
        }
        int nomor = bacaInt("Pilih: ", 1, pilihan.length);
        return pilihan[nomor - 1];
    }

    private String pilih(String judul, String[] pilihan) {
        System.out.println(judul);
        for (int i = 0; i < pilihan.length; i++) {
            System.out.println((i + 1) + ". " + pilihan[i]);
        }
        int nomor = bacaInt("Pilih: ", 1, pilihan.length);
        return pilihan[nomor - 1];
    }

    private int pilihJenis() {
        System.out.println("Jenis menu:\n1. Makanan\n2. Minuman");
        return bacaInt("Pilih: ", 1, 2);
    }

    // Membaca angka; input bukan angka ditangani dengan try-catch lalu diulang.
    private int bacaInt(String label, int min, int max) {
        while (true) {
            System.out.print(label);
            String input = scanner.nextLine().trim();
            try {
                int nilai = Integer.parseInt(input);
                if (nilai >= min && nilai <= max) {
                    return nilai;
                }
                System.out.println("[!] Pilihan harus antara " + min + " dan " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("[!] Masukkan angka bulat, contoh: 1");
            }
        }
    }

    private double bacaHarga(String label) {
        while (true) {
            System.out.print(label);
            String input = scanner.nextLine().trim();
            try {
                double nilai = Double.parseDouble(input);
                if (nilai >= 0) {
                    return nilai;
                }
                System.out.println("[!] Harga tidak boleh negatif.");
            } catch (NumberFormatException e) {
                System.out.println("[!] Masukkan angka, contoh: 25000");
            }
        }
    }

    private String bacaTeks(String label) {
        while (true) {
            System.out.print(label);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("[!] Input tidak boleh kosong.");
        }
    }

    private boolean bacaYaTidak(String label) {
        while (true) {
            System.out.print(label + " (y/t): ");
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("y")) {
                return true;
            }
            if (input.equalsIgnoreCase("t")) {
                return false;
            }
            System.out.println("[!] Ketik y atau t.");
        }
    }
}
