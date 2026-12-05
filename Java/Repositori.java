import java.util.ArrayList;
public class Repositori<T> {
    private final ArrayList<T> data = new ArrayList<>();
    public void tambah(T item) { if (item == null) throw new IllegalArgumentException("Data tidak boleh null"); data.add(item); }
    private void cek(int indeks) throws IndeksInvalidException { if (indeks < 0 || indeks >= data.size()) throw new IndeksInvalidException("Indeks tidak valid: " + indeks); }
    public T ambil(int indeks) throws IndeksInvalidException { cek(indeks); return data.get(indeks); }
    public void hapus(int indeks) throws IndeksInvalidException { cek(indeks); data.remove(indeks); }
    public int ukuran() { return data.size(); }
    public void tampilSemua() { for (T item : data) System.out.println(item); }
}
