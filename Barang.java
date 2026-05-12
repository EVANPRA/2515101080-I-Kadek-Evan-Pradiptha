public class Barang {
    private String namaBarang;
    private double harga;
    private int stok;

    public Barang(String namaBarang, double harga, int stok) {
        this.namaBarang = namaBarang;
        this.harga = harga;
        this.stok = stok;
    }

    // Logika CHECK BARANG
    public boolean isReady(int jumlah) {
        return this.stok >= jumlah;
    }

    public void kurangiStok(int jumlah) {
        this.stok -= jumlah;
    }

    public double getHarga() { return harga; }
    public String getNamaBarang() { return namaBarang; }
}