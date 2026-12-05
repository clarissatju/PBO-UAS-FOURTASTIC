public abstract class Pembayaran {
    protected final double total;
    private final String metode;
    private final boolean terkonfirmasi;
    private final double jumlahBayar;

    public Pembayaran(double total, double jumlahBayar, String metode, boolean terkonfirmasi) {
        this.metode = metode;
        this.terkonfirmasi = terkonfirmasi;
        if (total < 0 || jumlahBayar < 0) {
            throw new IllegalArgumentException("Nilai pembayaran tidak boleh negatif.");
        }
        this.total = total;
        this.jumlahBayar = jumlahBayar;
    }

    public boolean pembayaranCukup() {
        return terkonfirmasi && jumlahBayar >= total;
    }

    public double hitungKembalian() {
        if (!pembayaranCukup()) throw new IllegalStateException("Pembayaran belum cukup.");
        return jumlahBayar - total;
    }

    public double getTotal() { return total; }
    public double getJumlahBayar() { return jumlahBayar; }
    public String getMetode() { return metode; }
    public abstract boolean prosesPembayaran();
    public void tampilInfo() {
        System.out.printf("%s | Total Rp %.2f | Bayar Rp %.2f | Konfirmasi %s%n", metode, total, jumlahBayar, terkonfirmasi);
    }
    @Override public String toString() { return getMetode() + " Rp " + getTotal(); }
}
