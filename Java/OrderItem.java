public class OrderItem {
    private final MenuItem menu;
    private final int jumlah;
    private final String catatan;

    public OrderItem(MenuItem menu, int jumlah, String catatan) {
        if (menu == null) throw new IllegalArgumentException("Menu tidak boleh kosong.");
        if (jumlah <= 0) throw new IllegalArgumentException("Jumlah harus lebih dari nol.");
        this.menu = menu;
        this.jumlah = jumlah;
        this.catatan = catatan == null ? "" : catatan;
    }

    public MenuItem getMenu() { return menu; }
    public int getJumlah() { return jumlah; }
    public String getCatatan() { return catatan; }

    public double subtotal() {
        return menu.getHarga() * jumlah;
    }

    public void tampilInfo(int nomor) {
        System.out.printf("%d. %s x%d | catatan: %s | Rp %.0f%n",
                nomor, menu.getNama(), jumlah,
                catatan.isEmpty() ? "-" : catatan, subtotal());
    }
}
