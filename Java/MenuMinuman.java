public class MenuMinuman extends MenuItem {
    private final String satuanGelas = "gelas";
    public MenuMinuman(String nama, String kategori, double harga, int stok) {
        super(nama, kategori, harga, stok);
    }

    @Override
    public String getJenis() {
        return "Minuman";
    }
    @Override public void tampilInfo() { super.tampilInfo(); System.out.println("Satuan: " + satuanGelas); }
}
