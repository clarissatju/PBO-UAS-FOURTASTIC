public abstract class Meja {
    protected final int nomor;
    private final int kapasitas;
    private String status;
    private int jumlahTamu;

    public Meja(int nomor, int kapasitas) {
        if (nomor <= 0 || kapasitas <= 0) {
            throw new IllegalArgumentException("Nomor dan kapasitas harus positif.");
        }
        this.nomor = nomor;
        this.kapasitas = kapasitas;
        this.status = "KOSONG";
        this.jumlahTamu = 0;
    }

    public int getNomor() { return nomor; }
    public int getKapasitas() { return kapasitas; }
    public String getStatus() { return status; }
    public int getJumlahTamu() { return jumlahTamu; }

    public void buka(int tamu) throws TableNotAvailableException {
        if (!status.equals("KOSONG")) {
            throw new TableNotAvailableException("Meja " + nomor + " sedang digunakan.");
        }
        if (tamu <= 0 || !kapasitasCukup(tamu)) {
            throw new IllegalArgumentException("Jumlah tamu harus antara 1 dan " + kapasitas + ".");
        }
        jumlahTamu = tamu;
        status = "TERISI";
    }

    public void kosongkan() {
        status = "KOSONG";
        jumlahTamu = 0;
    }

    public void tampilInfo() {
        System.out.println("Meja " + nomor + " | kapasitas " + kapasitas
                + " | status " + status + " | tamu " + jumlahTamu);
    }
    public abstract boolean kapasitasCukup(int tamu);
    @Override public String toString() { return "Meja " + getNomor(); }
}
