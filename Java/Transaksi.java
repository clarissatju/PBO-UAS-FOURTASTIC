import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Transaksi {
    private final int orderId;
    private final LocalDateTime waktu;
    private final double subtotal, diskon, total, bayar, kembalian;
    private final String metode;
    private final ArrayList<OrderItem> items;
    public Transaksi(Order order, double diskon, double total, double bayar, String metode) {
        this.orderId = order.getId(); this.waktu = LocalDateTime.now();
        this.subtotal = order.hitungTotal(); this.diskon = diskon;
        this.total = total; this.bayar = bayar; this.kembalian = Math.max(0, bayar-total);
        this.metode = metode; this.items = new ArrayList<>(order.getItems());
    }
    public int getOrderId() { return orderId; }
    public LocalDateTime getWaktu() { return waktu; }
    public double getTotal() { return total; }
    public double getDiskon() { return diskon; }
    public double getSubtotal() { return subtotal; }
    public double getBayar() { return bayar; }
    public double getKembalian() { return kembalian; }
    public String getMetode() { return metode; }
    public List<OrderItem> getItems() { return Collections.unmodifiableList(items); }
}
