// Custom exception (Pertemuan 11): dipakai untuk semua data yang tidak valid
// (harga negatif, jumlah <= 0, pilihan atribut tidak dikenal, dll).
public class DataTidakValidException extends RuntimeException {
    public DataTidakValidException(String pesan) {
        super(pesan);
    }
}
