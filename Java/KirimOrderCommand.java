import java.util.Queue;
public class KirimOrderCommand implements KitchenCommand {
    private final Order order;
    private final Queue<Order> antrian;
    public KirimOrderCommand(Order order, Queue<Order> antrian) {
        this.order = order; this.antrian = antrian;
    }
    @Override public void execute() {
        if (order.getItems().isEmpty()) throw new IllegalStateException("Order masih kosong.");
        order.konfirmasi();
        if (!antrian.contains(order)) antrian.offer(order);
        System.out.println("Order #" + order.getId() + " dikirim ke antrian dapur.");
    }
}
