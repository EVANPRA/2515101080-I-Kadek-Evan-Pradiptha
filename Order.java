import java.util.HashMap;
import java.util.Map;

public class Order {
    private String idOrder;
    private User pembeli;
    private Map<Barang, Integer> keranjang = new HashMap<>();

    public Order(String idOrder, User pembeli) {
        this.idOrder = idOrder;
        this.pembeli = pembeli;
    }

    public void tambahBarang(Barang barang, int jumlah) {
        // Validasi Check Barang sebelum masuk keranjang
        if (barang.isReady(jumlah)) {
            keranjang.put(barang, jumlah);
            barang.kurangiStok(jumlah);
            System.out.println("Berhasil: " + jumlah + " " + barang.getNamaBarang() + " masuk keranjang.");
        } else {
            System.out.println("Gagal: Stok " + barang.getNamaBarang() + " tidak cukup!");
        }
    }

    public double hitungTotal() {
        double total = 0;
        for (Map.Entry<Barang, Integer> entry : keranjang.entrySet()) {
            // Rumus: Harga Barang * Jumlah
            total += entry.getKey().getHarga() * entry.getValue();
        }
        return total;
    }
}