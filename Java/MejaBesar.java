public class MejaBesar extends Meja {
    private final int batasBesar;
    public MejaBesar(int nomor, int kapasitas) { super(nomor, kapasitas); this.batasBesar = kapasitas; }
    @Override public boolean kapasitasCukup(int tamu) { return tamu > 0 && tamu <= batasBesar; }
    @Override public void tampilInfo() { super.tampilInfo(); System.out.println("MejaBesar: kapasitas " + batasBesar); }
}
