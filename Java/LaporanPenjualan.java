import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LaporanPenjualan {
    public static void harian(List<Transaksi> transaksi, LocalDate tanggal) {
        int jumlah = 0; double pendapatan = 0;
        for (Transaksi t : transaksi) if (t.getWaktu().toLocalDate().equals(tanggal)) {
            jumlah++; pendapatan += t.getTotal();
            System.out.printf("Order #%d | %s | Rp %.0f%n", t.getOrderId(), t.getMetode(), t.getTotal());
        }
        System.out.printf("Tanggal %s | Transaksi: %d | Pendapatan: Rp %.0f%n", tanggal, jumlah, pendapatan);
    }
    public static void terlaris(List<Transaksi> transaksi, int topN) {
        if (topN <= 0) throw new IllegalArgumentException("Top N harus positif.");
        Map<String,Integer> jumlah = new HashMap<>();
        for (Transaksi t : transaksi) for (OrderItem item : t.getItems())
            jumlah.merge(item.getMenu().getNama(), item.getJumlah(), Integer::sum);
        ArrayList<Map.Entry<String,Integer>> urutan = new ArrayList<>(jumlah.entrySet());
        urutan.sort(Comparator.<Map.Entry<String,Integer>>comparingInt(Map.Entry::getValue).reversed().thenComparing(Map.Entry::getKey));
        if (urutan.isEmpty()) System.out.println("Belum ada penjualan.");
        for (int i=0; i<Math.min(topN,urutan.size()); i++)
            System.out.printf("%d. %s - %d porsi%n", i+1, urutan.get(i).getKey(), urutan.get(i).getValue());
    }
}
