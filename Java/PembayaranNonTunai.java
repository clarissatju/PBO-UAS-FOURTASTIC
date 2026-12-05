public class PembayaranNonTunai extends Pembayaran {
    private final boolean konfirmasiKasir;
    public PembayaranNonTunai(double total, String metode, boolean konfirmasiKasir) {
        super(total, total, metode, konfirmasiKasir);
        if (!metode.equals("QRIS") && !metode.equals("KARTU")) throw new IllegalArgumentException("Metode tidak valid.");
        this.konfirmasiKasir = konfirmasiKasir;
    }
    @Override public boolean prosesPembayaran() { return konfirmasiKasir; }
    @Override public void tampilInfo() { super.tampilInfo(); System.out.println("Konfirmasi kasir: " + konfirmasiKasir); }
}
