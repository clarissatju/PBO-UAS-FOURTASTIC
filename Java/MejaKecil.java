public class MejaKecil extends Meja {
    private final int batasKecil;
    public MejaKecil(int nomor, int kapasitas) { super(nomor, kapasitas); this.batasKecil = kapasitas; }
    @Override public boolean kapasitasCukup(int tamu) { return tamu > 0 && tamu <= batasKecil && tamu <= 4; }
    @Override public void tampilInfo() { super.tampilInfo(); System.out.println("MejaKecil: kapasitas " + batasKecil); }
}
