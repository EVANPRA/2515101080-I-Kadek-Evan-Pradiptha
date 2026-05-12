public class Payment {
    private String paymentId;
    private String metodeBayar; // Contoh: "Transfer Bank", "OVO", "Cash"
    private double jumlahBayar;
    private String statusPembayaran; // "Pending", "Success", "Failed"

    public Payment(String paymentId, String metodeBayar, double jumlahBayar) {
        this.paymentId = paymentId;
        this.metodeBayar = metodeBayar;
        this.jumlahBayar = jumlahBayar;
        this.statusPembayaran = "Pending";
    }

    public void konfirmasiBayar() {
        this.statusPembayaran = "Success";
        System.out.println("Pembayaran via " + metodeBayar + " senilai Rp" + jumlahBayar + " BERHASIL.");
    }

    // Getter
    public String getStatusPembayaran() { return statusPembayaran; }
}