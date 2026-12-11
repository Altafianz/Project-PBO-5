// Custom exception: dilempar jika nomor/nama menu yang dipilih tidak ada.
public class MenuTidakDitemukanException extends RuntimeException {
    public MenuTidakDitemukanException(String pesan) {
        super(pesan);
    }
}
