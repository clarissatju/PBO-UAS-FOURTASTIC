public class PembayaranTunai extends Pembayaran {
    private final double uangTunai;
    public PembayaranTunai(double total, double uangTunai) {
        super(total, uangTunai, "TUNAI", true);
        this.uangTunai = uangTunai;
    }
    @Override public boolean prosesPembayaran() { return uangTunai >= total; }
    @Override public void tampilInfo() {
        super.tampilInfo();
        System.out.printf("Uang tunai: %.2f | Kembalian: %.2f%n", uangTunai, pembayaranCukup() ? hitungKembalian() : 0);
    }
}
