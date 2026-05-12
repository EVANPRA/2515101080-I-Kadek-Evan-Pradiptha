public class Main {
    public static void main(String[] args) {
        // Inisialisasi Data
        User pelanggan = new User("Budi", "12345");
        Barang b1 = new Barang("Mouse", 150000, 10);
        Barang b2 = new Barang("Keyboard", 350000, 5);

        // Proses Order
        Order transaksi = new Order("TRX-99", pelanggan);
        transaksi.tambahBarang(b1, 2); // 2 x 150rb = 300rb
        transaksi.tambahBarang(b2, 1); // 1 x 350rb = 350rb

        // Hitung Total
        double totalYangHarusDibayar = transaksi.hitungTotal();
        System.out.println("Total Pembayaran: Rp" + totalYangHarusDibayar);

        // Proses Payment
        Payment bayar = new Payment("PAY-01", "E-Wallet", totalYangHarusDibayar);
        bayar.konfirmasiBayar();
    }
}