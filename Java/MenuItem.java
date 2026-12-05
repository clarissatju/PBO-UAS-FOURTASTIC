public abstract class MenuItem {
    private final String nama;
    private final String kategori;
    private double harga;
    private int stok;

    public MenuItem(String nama, String kategori, double harga, int stok) {
        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama menu wajib diisi.");
        }
        if (kategori == null || kategori.trim().isEmpty()) {
            throw new IllegalArgumentException("Kategori wajib diisi.");
        }
        if (harga < 0 || stok < 0) {
            throw new IllegalArgumentException("Harga dan stok tidak boleh negatif.");
        }
        this.nama = nama;
        this.kategori = kategori;
        this.harga = harga;
        this.stok = stok;
    }

    public String getNama() { return nama; }
    public String getKategori() { return kategori; }
    public double getHarga() { return harga; }
    public int getStok() { return stok; }

    public void setHarga(double harga) {
        if (harga < 0) throw new IllegalArgumentException("Harga tidak boleh negatif.");
        this.harga = harga;
    }

    public void kurangiStok(int jumlah) {
        if (jumlah <= 0) throw new IllegalArgumentException("Jumlah harus lebih dari nol.");
        if (jumlah > stok) throw new IllegalArgumentException("Stok " + nama + " tidak mencukupi.");
        stok -= jumlah;
    }

    public void tambahStok(int jumlah) {
        if (jumlah <= 0) throw new IllegalArgumentException("Penambahan stok harus lebih dari nol.");
        stok += jumlah;
    }

    public abstract String getJenis();

    public void tampilInfo() {
        System.out.printf("%-20s | %-12s | %-10s | Rp %10.0f | stok %d%n",
                nama, kategori, getJenis(), harga, stok);
    }
    @Override public String toString() { return getNama() + " - " + getJenis(); }
}
