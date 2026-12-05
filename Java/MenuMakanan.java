public class MenuMakanan extends MenuItem {
    private final String satuanPorsi = "porsi";
    public MenuMakanan(String nama, String kategori, double harga, int stok) {
        super(nama, kategori, harga, stok);
    }

    @Override
    public String getJenis() {
        return "Makanan";
    }
    @Override public void tampilInfo() { super.tampilInfo(); System.out.println("Satuan: " + satuanPorsi); }
}
