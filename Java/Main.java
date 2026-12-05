
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Iterator;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class Main {
    private static final Scanner input = new Scanner(System.in);
    private static final ArrayList<MenuItem> daftarMenu = new ArrayList<>();
    private static final ArrayList<Meja> daftarMeja = new ArrayList<>();
    private static final ArrayList<Order> daftarOrder = new ArrayList<>();
    private static int nomorOrderBerikutnya = 1;
    // UAS: data transaksi, dapur, dan status order selesai
    private static final ArrayList<Transaksi> riwayatTransaksi = new ArrayList<>();
    private static final Queue<Order> antrianDapur = new ArrayDeque<>();
    private static final Set<Integer> orderSelesai = new HashSet<>();

    // Input teks yang boleh kosong
    private static String bacaString(String pesan) {
        System.out.print(pesan);
        return input.nextLine().trim();
    }

    // Input teks yang wajib diisi
    private static String bacaStringWajib(String pesan, String namaInput) {
        while (true) {
            System.out.print(pesan);
            String nilai = input.nextLine().trim();

            if (nilai.isEmpty()) {
                System.out.println(
                    namaInput + " tidak boleh kosong. Silakan isi kembali."
                );
            } else {
                return nilai;
            }
        }
    }

    // Input bilangan bulat
    private static int bacaInt(String pesan) {
        while (true) {
            String nilai = bacaStringWajib(pesan, "Input");

            try {
                return Integer.parseInt(nilai);
            } catch (NumberFormatException e) {
                System.out.println(
                    "Angka tidak valid. Masukkan bilangan bulat yang benar."
                );
            }
        }
    }

    // Input angka desimal
    private static double bacaDouble(String pesan) {
        while (true) {
            String nilai = bacaStringWajib(pesan, "Input");

            try {
                if (nilai.matches("[0-9]{1,3}(\\.[0-9]{3})+")) nilai = nilai.replace(".", "");
                double angka = Double.parseDouble(nilai.replace(',', '.'));

                if (Double.isNaN(angka) || Double.isInfinite(angka)) {
                    System.out.println(
                        "Angka tidak valid. Masukkan angka yang benar."
                    );
                    continue;
                }

                return angka;
            } catch (NumberFormatException e) {
                System.out.println(
                    "Angka tidak valid. Masukkan angka yang benar."
                );
            }
        }
    }

    private static MenuItem cariMenu(String nama)
            throws MenuItemNotFoundException {
        for (MenuItem menu : daftarMenu) {
            if (menu.getNama().equalsIgnoreCase(nama)) {
                return menu;
            }
        }

        throw new MenuItemNotFoundException(
            "Menu '" + nama + "' tidak ditemukan."
        );
    }

    private static Meja cariMeja(int nomor) {
        for (Meja meja : daftarMeja) {
            if (meja.getNomor() == nomor) {
                return meja;
            }
        }

        throw new IllegalArgumentException(
            "Meja " + nomor + " tidak terdaftar."
        );
    }

    private static Order cariOrder(int id) {
        for (Order order : daftarOrder) {
            if (order.getId() == id) {
                return order;
            }
        }

        throw new IllegalArgumentException(
            "Order #" + id + " tidak ditemukan."
        );
    }

    // Registrasi menu
    private static void registrasiMenu() {
        String nama = bacaStringWajib("Nama menu: ", "Nama menu");
        String kategori = bacaStringWajib("Kategori: ", "Kategori");

        // Harga harus lebih dari nol
        double harga;
        while (true) {
            harga = bacaDouble("Harga: ");

            if (harga <= 0) {
                System.out.println(
                    "Harga menu tidak valid. Harga harus lebih dari 0."
                );
            } else {
                break;
            }
        }

        // Stok awal tidak boleh negatif
        int stok;
        while (true) {
            stok = bacaInt("Stok awal: ");

            if (stok < 0) {
                System.out.println(
                    "Stok tidak valid. Stok tidak boleh negatif."
                );
            } else {
                break;
            }
        }

        // Jenis menu harus dipilih
        String jenis;
        while (true) {
            jenis = bacaStringWajib(
                "Jenis menu (1=Makanan, 2=Minuman): ",
                "Jenis menu"
            );

            if (jenis.equals("1") || jenis.equals("2")) {
                break;
            }

            System.out.println(
                "Jenis menu tidak valid. Pilih 1 atau 2."
            );
        }

        // Periksa nama menu yang sudah terdaftar
        for (MenuItem menu : daftarMenu) {
            if (menu.getNama().equalsIgnoreCase(nama)) {
                System.out.println(
                    "Nama menu sudah terdaftar. Registrasi dibatalkan."
                );
                return;
            }
        }

        MenuItem menu;

        if (jenis.equals("1")) {
            menu = new MenuMakanan(nama, kategori, harga, stok);
        } else {
            menu = new MenuMinuman(nama, kategori, harga, stok);
        }

        daftarMenu.add(menu);
        System.out.println("Menu berhasil didaftarkan.");
    }

    // Registrasi meja
    private static void registrasiMeja() {
        int nomor = bacaInt("Nomor meja: ");
        int kapasitas = bacaInt("Kapasitas meja: ");

        for (Meja meja : daftarMeja) {
            if (meja.getNomor() == nomor) {
                throw new IllegalArgumentException(
                    "Nomor meja sudah terdaftar."
                );
            }
        }

        if (nomor <= 0 || kapasitas <= 0) {
            throw new IllegalArgumentException(
                "Nomor dan kapasitas meja harus lebih dari 0."
            );
        }

        daftarMeja.add(kapasitas <= 4 ? new MejaKecil(nomor, kapasitas) : new MejaBesar(nomor, kapasitas));
        System.out.println("Meja berhasil didaftarkan.");
    }

    // Menambah stok menu
    private static void tambahStok()
            throws MenuItemNotFoundException {
        String nama = bacaStringWajib("Nama menu: ", "Nama menu");
        MenuItem menu = cariMenu(nama);

        int jumlah = bacaInt("Jumlah tambahan stok: ");
        menu.tambahStok(jumlah);

        System.out.println("Stok sekarang: " + menu.getStok());
    }

    // Membuka meja
    private static void bukaMeja()
            throws TableNotAvailableException {
        int nomor = bacaInt("Nomor meja: ");
        Meja meja = cariMeja(nomor);

        int tamu = bacaInt("Jumlah tamu: ");
        meja.buka(tamu);

        Order order = tamu == 1 ? new OrderIndividu(nomorOrderBerikutnya++, meja) : new OrderKelompok(nomorOrderBerikutnya++, meja);
        daftarOrder.add(order);

        System.out.println(
            "Meja dibuka. Order baru #" + order.getId()
        );
    }

    // Menambahkan item ke order
    private static void tambahPesanan()
            throws MenuItemNotFoundException {
        int id = bacaInt("Nomor order: ");
        Order order = cariOrder(id);
        if (orderSelesai.contains(id)) throw new IllegalStateException("Order sudah selesai dibayar.");

        String nama = bacaStringWajib("Nama menu: ", "Nama menu");
        MenuItem menu = cariMenu(nama);

        int jumlah = bacaInt("Jumlah: ");

        // Catatan khusus boleh kosong
        String catatan = bacaString(
            "Catatan khusus (boleh kosong): "
        );

        order.tambahItem(menu, jumlah, catatan);

        System.out.println(
            "Item berhasil ditambahkan. Sisa stok: "
            + menu.getStok()
        );
    }

    // Melihat total order
    private static void lihatTotalOrder() {
        int id = bacaInt("Nomor order: ");
        Order order = cariOrder(id);
        order.tampilInfo();
    }

    // UAS F11-F16: split bill, diskon, pembayaran, kembalian, struk, tutup meja
    private static void prosesPembayaran() {
        int id = bacaInt("Nomor order: ");
        Order order = cariOrder(id);
        if (orderSelesai.contains(id)) throw new IllegalStateException("Order sudah dibayar.");
        if (order.getItems().isEmpty()) throw new IllegalArgumentException("Order belum memiliki item.");
        double subtotal = order.hitungTotal();
        int persen = bacaInt("Diskon persen (0-100): ");
        if (persen < 0 || persen > 100) throw new IllegalArgumentException("Diskon harus 0-100.");
        String voucher = bacaString("Kode voucher (kosong jika tidak ada, FOURTASTIC10 untuk 10%): ");
        double voucherPersen = 0;
        if (!voucher.isEmpty()) {
            if (!voucher.equalsIgnoreCase("FOURTASTIC10")) throw new IllegalArgumentException("Voucher tidak valid.");
            voucherPersen = 10;
        }
        double setelahDiskon = subtotal * (1 - persen/100.0);
        double total = Math.round(setelahDiskon * (1 - voucherPersen/100.0) * 100) / 100.0;
        double diskon = subtotal - total;
        System.out.printf("Subtotal Rp %.0f | Diskon Rp %.0f | Total Rp %.0f%n", subtotal, diskon, total);
        int n = bacaInt("Split bill untuk berapa tamu? (1 = tidak split): ");
        if (n < 1 || n > order.batasSplit())
            throw new IllegalArgumentException("Jumlah split harus antara 1 dan jumlah tamu di meja.");
        // UAS: setiap tamu membayar bagian masing-masing, metode boleh berbeda.
        // Pembayaran baru dicatat sebagai transaksi selesai jika semua bagian lunas.
        double[] bagian = SplitBill.bagiRata(total, n);
        double totalDiterima = 0;
        double totalKembalian = 0;
        StringBuilder rincianMetode = new StringBuilder();
        for (int i = 0; i < n; i++) {
            double tagihan = bagian[i];
            System.out.printf("\nTamu %d dari %d | Tagihan Rp %.2f%n", i + 1, n, tagihan);
            String metode = bacaStringWajib("Metode (1=Tunai, 2=QRIS, 3=Kartu, 0=Batal): ", "Metode");
            if (metode.equals("0")) {
                System.out.println("Pembayaran dibatalkan; order tetap aktif dan meja tetap TERISI.");
                return;
            }
            if (!metode.equals("1") && !metode.equals("2") && !metode.equals("3")) {
                System.out.println("Metode tidak valid. Silakan ulangi pembayaran dari awal.");
                return;
            }
            String namaMetode = metode.equals("1") ? "TUNAI" : metode.equals("2") ? "QRIS" : "KARTU";
            double diterima;
            Pembayaran pembayaran;
            if (metode.equals("1")) {
                diterima = bacaDouble("Uang tunai diterima: Rp ");
                pembayaran = new PembayaranTunai(tagihan, diterima);
                if (!pembayaran.prosesPembayaran()) {
                    System.out.println("Uang kurang. Pembayaran dibatalkan, order tetap aktif.");
                    return;
                }
                totalKembalian += pembayaran.hitungKembalian();
            } else {
                String konfirmasi = bacaStringWajib("Pembayaran " + namaMetode + " berhasil? (y/n): ", "Konfirmasi");
                pembayaran = new PembayaranNonTunai(tagihan, namaMetode, konfirmasi.equalsIgnoreCase("y"));
                if (!pembayaran.prosesPembayaran()) {
                    System.out.println("Belum terkonfirmasi. Pembayaran dibatalkan, order tetap aktif.");
                    return;
                }
                diterima = tagihan;
            }
            totalDiterima += diterima;
            if (i > 0) rincianMetode.append(", ");
            rincianMetode.append("Tamu ").append(i + 1).append(": ").append(namaMetode);
            System.out.printf("Bagian tamu %d terkonfirmasi.%n", i + 1);
        }
        String metodeGabungan = n == 1 ? rincianMetode.toString().replace("Tamu 1: ", "") : "SPLIT (" + rincianMetode + ")";
        Transaksi t = new Transaksi(order, diskon, total, totalDiterima, metodeGabungan);
        riwayatTransaksi.add(t);
        orderSelesai.add(id);
        antrianDapur.remove(order);
        order.lunas();
        new Struk().cetak(order, t);
        System.out.printf("Diskon: Rp %.2f | %s | Split: %d tamu%n", diskon, rincianMetode, n);
        System.out.printf("Total kembalian tunai: Rp %.2f%n", totalKembalian);
        order.getMeja().kosongkan();
        System.out.println("Pembayaran berhasil. Meja kembali KOSONG.");
    }

    private static void kirimKeDapur() {
        int id = bacaInt("Nomor order: ");
        Order order = cariOrder(id);
        if (orderSelesai.contains(id)) throw new IllegalStateException("Order sudah selesai.");
        KitchenCommand command = new KirimOrderCommand(order, antrianDapur);
        command.execute();
    }

    private static void tampilAntrianDapur() {
        System.out.println("=== KITCHEN DISPLAY (ITERATOR) ===");
        Iterator<Order> iterator = antrianDapur.iterator();
        if (!iterator.hasNext()) System.out.println("Tidak ada antrian dapur.");
        while (iterator.hasNext()) {
            Order order = iterator.next();
            System.out.println("DIKONFIRMASI - Order #" + order.getId());
            order.tampilInfo();
        }
    }

    private static void laporanHarian() {
        String tanggal = bacaString("Tanggal (YYYY-MM-DD, kosong = hari ini): ");
        LocalDate hari = tanggal.isEmpty() ? LocalDate.now() : LocalDate.parse(tanggal);
        LaporanPenjualan.harian(riwayatTransaksi, hari);
    }

    private static void laporanTerlaris() {
        int n = bacaInt("Tampilkan top berapa menu? ");
        LaporanPenjualan.terlaris(riwayatTransaksi, n);
    }

    // Melihat semua data
    private static void tampilSemuaData() {
        System.out.println("\n=== DAFTAR MENU ===");

        if (daftarMenu.isEmpty()) {
            System.out.println("Belum ada menu.");
        }

        for (MenuItem menu : daftarMenu) {
            menu.tampilInfo();
        }

        System.out.println("\n=== DAFTAR MEJA ===");

        if (daftarMeja.isEmpty()) {
            System.out.println("Belum ada meja.");
        }

        for (Meja meja : daftarMeja) {
            meja.tampilInfo();
        }

        System.out.println("\n=== DAFTAR ORDER ===");

        if (daftarOrder.isEmpty()) {
            System.out.println("Belum ada order.");
        }

        for (Order order : daftarOrder) {
            order.tampilInfo();
        }
    }

    private static void demoPembayaran() throws Exception {
        
        Pembayaran a = new PembayaranTunai(25000, 30000);
        Pembayaran b = new PembayaranNonTunai(35000, "QRIS", true);
        Pembayaran c = new PembayaranNonTunai(15000, "KARTU", true);
        ArrayList<Pembayaran> daftar = new ArrayList<>();
        daftar.add(a); daftar.add(b); daftar.add(c);
        for (Pembayaran p : daftar) { p.tampilInfo(); System.out.println("Hasil method: " + p.prosesPembayaran()); }
        Repositori<Pembayaran> repo = new Repositori<>();
        repo.tambah(a); repo.tambah(b); repo.tambah(c);
        repo.tampilSemua(); System.out.println("Ukuran: " + repo.ukuran());
        System.out.println("Ambil: " + repo.ambil(0)); repo.hapus(2); repo.tampilSemua();
        HashMap<String, Pembayaran> map = new HashMap<>();
        map.put("ID01", a); map.put("ID02", b); map.put("ID03", c);
        System.out.println(map.get("ID01")); System.out.println(map.containsKey("ID02"));
        for (Map.Entry<String, Pembayaran> e : map.entrySet()) System.out.println(e.getKey() + " : " + e.getValue());
        try { repo.ambil(99); } catch (IndeksInvalidException e) { System.out.println(e.getMessage()); } catch (IndexOutOfBoundsException e) { System.out.println(e.getMessage()); } finally { System.out.println("Pemeriksaan selesai"); }
        try { daftar.get(99); } catch (IndexOutOfBoundsException e) { System.out.println("Indeks ArrayList salah"); }
        try { repo.hapus(-1); } catch (IndeksInvalidException e) { System.out.println(e.getMessage()); }
        try { repo.tambah(null); } catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
        Validatable validator = new Validatable() { @Override public boolean isValid() { return a.pembayaranCukup(); } };
        System.out.println("Valid: " + validator.isValid());
    }

    private static void demoMenu() throws Exception {
        
        MenuItem a = new MenuMakanan("Nasi", "Utama", 25000, 10);
        MenuItem b = new MenuMinuman("Jus", "Minuman", 15000, 5);
        MenuItem c = new MenuMakanan("Mie", "Utama", 20000, 8);
        ArrayList<MenuItem> daftar = new ArrayList<>();
        daftar.add(a); daftar.add(b); daftar.add(c);
        for (MenuItem p : daftar) { p.tampilInfo(); System.out.println("Hasil method: " + p.getJenis()); }
        Repositori<MenuItem> repo = new Repositori<>();
        repo.tambah(a); repo.tambah(b); repo.tambah(c);
        repo.tampilSemua(); System.out.println("Ukuran: " + repo.ukuran());
        System.out.println("Ambil: " + repo.ambil(0)); repo.hapus(2); repo.tampilSemua();
        HashMap<String, MenuItem> map = new HashMap<>();
        map.put("ID01", a); map.put("ID02", b); map.put("ID03", c);
        System.out.println(map.get("ID01")); System.out.println(map.containsKey("ID02"));
        for (Map.Entry<String, MenuItem> e : map.entrySet()) System.out.println(e.getKey() + " : " + e.getValue());
        try { repo.ambil(99); } catch (IndeksInvalidException e) { System.out.println(e.getMessage()); } catch (IndexOutOfBoundsException e) { System.out.println(e.getMessage()); } finally { System.out.println("Pemeriksaan selesai"); }
        try { daftar.get(99); } catch (IndexOutOfBoundsException e) { System.out.println("Indeks ArrayList salah"); }
        try { repo.hapus(-1); } catch (IndeksInvalidException e) { System.out.println(e.getMessage()); }
        try { repo.tambah(null); } catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
        Validatable validator = new Validatable() { @Override public boolean isValid() { return a.getStok() > 0; } };
        System.out.println("Valid: " + validator.isValid());
    }

    private static void demoOrder() throws Exception {
        Meja m1 = new MejaKecil(1, 2); m1.buka(1); Meja m2 = new MejaBesar(2, 6); m2.buka(4);
        Order a = new OrderIndividu(1, m1);
        Order b = new OrderKelompok(2, m2);
        Order c = new OrderKelompok(3, m2);
        ArrayList<Order> daftar = new ArrayList<>();
        daftar.add(a); daftar.add(b); daftar.add(c);
        for (Order p : daftar) { p.tampilInfo(); System.out.println("Hasil method: " + p.batasSplit()); }
        Repositori<Order> repo = new Repositori<>();
        repo.tambah(a); repo.tambah(b); repo.tambah(c);
        repo.tampilSemua(); System.out.println("Ukuran: " + repo.ukuran());
        System.out.println("Ambil: " + repo.ambil(0)); repo.hapus(2); repo.tampilSemua();
        HashMap<String, Order> map = new HashMap<>();
        map.put("ID01", a); map.put("ID02", b); map.put("ID03", c);
        System.out.println(map.get("ID01")); System.out.println(map.containsKey("ID02"));
        for (Map.Entry<String, Order> e : map.entrySet()) System.out.println(e.getKey() + " : " + e.getValue());
        try { repo.ambil(99); } catch (IndeksInvalidException e) { System.out.println(e.getMessage()); } catch (IndexOutOfBoundsException e) { System.out.println(e.getMessage()); } finally { System.out.println("Pemeriksaan selesai"); }
        try { daftar.get(99); } catch (IndexOutOfBoundsException e) { System.out.println("Indeks ArrayList salah"); }
        try { repo.hapus(-1); } catch (IndeksInvalidException e) { System.out.println(e.getMessage()); }
        try { repo.tambah(null); } catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
        Validatable validator = new Validatable() { @Override public boolean isValid() { return a.batasSplit() > 0; } };
        System.out.println("Valid: " + validator.isValid());
    }

    private static void demoMeja() throws Exception {
        
        Meja a = new MejaKecil(1, 2);
        Meja b = new MejaBesar(2, 6);
        Meja c = new MejaKecil(3, 4);
        ArrayList<Meja> daftar = new ArrayList<>();
        daftar.add(a); daftar.add(b); daftar.add(c);
        for (Meja p : daftar) { p.tampilInfo(); System.out.println("Hasil method: " + p.kapasitasCukup(5)); }
        Repositori<Meja> repo = new Repositori<>();
        repo.tambah(a); repo.tambah(b); repo.tambah(c);
        repo.tampilSemua(); System.out.println("Ukuran: " + repo.ukuran());
        System.out.println("Ambil: " + repo.ambil(0)); repo.hapus(2); repo.tampilSemua();
        HashMap<String, Meja> map = new HashMap<>();
        map.put("ID01", a); map.put("ID02", b); map.put("ID03", c);
        System.out.println(map.get("ID01")); System.out.println(map.containsKey("ID02"));
        for (Map.Entry<String, Meja> e : map.entrySet()) System.out.println(e.getKey() + " : " + e.getValue());
        try { repo.ambil(99); } catch (IndeksInvalidException e) { System.out.println(e.getMessage()); } catch (IndexOutOfBoundsException e) { System.out.println(e.getMessage()); } finally { System.out.println("Pemeriksaan selesai"); }
        try { daftar.get(99); } catch (IndexOutOfBoundsException e) { System.out.println("Indeks ArrayList salah"); }
        try { repo.hapus(-1); } catch (IndeksInvalidException e) { System.out.println(e.getMessage()); }
        try { repo.tambah(null); } catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
        Validatable validator = new Validatable() { @Override public boolean isValid() { return a.getKapasitas() > 0; } };
        System.out.println("Valid: " + validator.isValid());
    }

    private static void demoPBO() {
        try {
            demoPembayaran();
            demoMenu();
            demoOrder();
            demoMeja();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("demo")) {
            demoPBO();
            return;
        }
        while (true) {
            System.out.println(
                "\n===== FOURTASTIC - MENU KASIR ====="
            );
            System.out.println("1. Registrasi menu");
            System.out.println("2. Registrasi meja");
            System.out.println("3. Tambah stok menu");
            System.out.println("4. Buka meja");
            System.out.println("5. Tambah item ke order");
            System.out.println("6. Lihat total order");
            System.out.println(
                "7. Proses pembayaran dan cetak struk"
            );
            System.out.println("8. Lihat semua data");
            System.out.println("9. Kirim order ke dapur (Command)");
            System.out.println("10. Lihat antrian dapur (Iterator)");
            System.out.println("11. Laporan penjualan harian");
            System.out.println("12. Laporan menu terlaris");
            System.out.println("0. Keluar");

            try {
                int pilihan = bacaInt("Pilih menu: ");

                switch (pilihan) {
                    case 1:
                        registrasiMenu();
                        break;
                    case 2:
                        registrasiMeja();
                        break;
                    case 3:
                        tambahStok();
                        break;
                    case 4:
                        bukaMeja();
                        break;
                    case 5:
                        tambahPesanan();
                        break;
                    case 6:
                        lihatTotalOrder();
                        break;
                    case 7:
                        prosesPembayaran();
                        break;
                    case 8:
                        tampilSemuaData();
                        break;
                    case 9: kirimKeDapur(); break;
                    case 10: tampilAntrianDapur(); break;
                    case 11: laporanHarian(); break;
                    case 12: laporanTerlaris(); break;
                    case 0:
                        System.out.println(
                            "Program kasir selesai."
                        );
                        input.close();
                        return;
                    default:
                        System.out.println(
                            "Pilihan tidak tersedia."
                        );
                }
            } catch (
                MenuItemNotFoundException
                | TableNotAvailableException e
            ) {
                System.out.println("Peringatan: " + e.getMessage());
            } catch (
                IllegalArgumentException
                | IllegalStateException e
            ) {
                System.out.println("Proses gagal: " + e.getMessage());
            } catch (java.time.format.DateTimeParseException e) {
                System.out.println("Format tanggal salah. Gunakan YYYY-MM-DD.");
            }
        }
    }
}
