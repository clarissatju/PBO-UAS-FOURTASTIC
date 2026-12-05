public class OrderIndividu extends Order {
    private final int batasTamu;
    public OrderIndividu(int id, Meja meja) { super(id, meja); this.batasTamu = 1; }
    @Override public int batasSplit() { return batasTamu; }
    @Override public void tampilInfo() { super.tampilInfo(); System.out.println("Batas split: " + batasTamu); }
}
