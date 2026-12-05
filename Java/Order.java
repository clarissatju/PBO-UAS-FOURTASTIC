import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Order {
    protected final int id;
    private String status = "BARU";
    private final Meja meja;
    private final ArrayList<OrderItem> items;

    public Order(int id, Meja meja) {
        if (id <= 0 || meja == null) throw new IllegalArgumentException("ID order/meja tidak valid.");
        this.id = id;
        this.meja = meja;
        this.items = new ArrayList<>();
    }

    public int getId() { return id; }
    public int getNomorMeja() { return meja.getNomor(); }
    public Meja getMeja() { return meja; }
    public List<OrderItem> getItems() { return Collections.unmodifiableList(items); }

    public void tambahItem(MenuItem menu, int jumlah, String catatan) {
        if (menu == null) throw new IllegalArgumentException("Menu tidak ditemukan.");
        // Validasi stok terlebih dahulu. Stok baru dikurangi setelah item berhasil dibuat.
        if (jumlah <= 0) throw new IllegalArgumentException("Jumlah harus lebih dari nol.");
        if (jumlah > menu.getStok()) throw new IllegalArgumentException("Stok menu tidak mencukupi.");
        OrderItem item = new OrderItem(menu, jumlah, catatan);
        menu.kurangiStok(jumlah);
        items.add(item);
    }

    public double hitungTotal() {
        double total = 0;
        for (OrderItem item : items) total += item.subtotal();
        return total;
    }

    public void tampilInfo() {
        System.out.println("Order #" + id + " | meja " + getNomorMeja() + " | " + status);
        if (items.isEmpty()) System.out.println("Belum ada item pesanan.");
        for (int i = 0; i < items.size(); i++) items.get(i).tampilInfo(i + 1);
        System.out.printf("TOTAL: Rp %.0f%n", hitungTotal());
    }
    public String getStatus() { return status; }
    public void konfirmasi() { status = "DIKONFIRMASI"; }
    public void lunas() { status = "LUNAS"; }
    public abstract int batasSplit();
    @Override public String toString() { return "Order #" + getId(); }
}
