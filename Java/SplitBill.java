/** Pembagian tagihan rata dengan pembulatan dua angka desimal. */
public final class SplitBill {
    private SplitBill() {}
    public static double[] bagiRata(double total, int tamu) {
        if (!Double.isFinite(total) || total < 0 || tamu < 1)
            throw new IllegalArgumentException("Total atau jumlah tamu tidak valid.");
        long sen = Math.round(total * 100);
        long dasar = sen / tamu;
        long sisa = sen % tamu;
        double[] bagian = new double[tamu];
        for (int i = 0; i < tamu; i++) bagian[i] = (dasar + (i < sisa ? 1 : 0)) / 100.0;
        return bagian;
    }
}
