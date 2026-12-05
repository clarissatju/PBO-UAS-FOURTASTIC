public class OrderKelompok extends Order {
    private final int jumlahTamu;
    public OrderKelompok(int id, Meja meja) { super(id, meja); this.jumlahTamu = meja.getJumlahTamu(); }
    @Override public int batasSplit() { return jumlahTamu; }
    @Override public void tampilInfo() { super.tampilInfo(); System.out.println("Batas split: " + jumlahTamu); }
}
