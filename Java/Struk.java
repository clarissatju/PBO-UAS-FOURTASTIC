import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Struk {
    public void cetak(Order order, Transaksi pembayaran) {
        System.out.println("\n====================================");
        System.out.println("          FOURTASTIC RESTO");
        System.out.println("====================================");
        System.out.println("Tanggal : " + LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm")));
        System.out.println("Order   : #" + order.getId());
        System.out.println("Meja    : " + order.getNomorMeja());
        order.tampilInfo();
        System.out.printf("Diskon  : Rp %.2f%n", pembayaran.getDiskon());
        System.out.println("Metode  : " + pembayaran.getMetode());
        System.out.printf("Total   : Rp %.0f%n", pembayaran.getTotal());
        System.out.printf("Bayar   : Rp %.0f%n", pembayaran.getBayar());
        System.out.printf("Kembali : Rp %.0f%n", pembayaran.getKembalian());
        System.out.println("====================================");
        System.out.println("       Terima kasih!");
        System.out.println("====================================");
    }
}
