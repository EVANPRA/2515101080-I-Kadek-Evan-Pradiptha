public class User {
    // Atribut private sesuai diagram (-)
    private String nama;
    private String password;

    // Constructor untuk inisialisasi
    public User(String nama, String password) {
        this.nama = nama;
        this.password = password;
    }

    // Getter dan Setter (Opsional, agar data bisa dikelola)
    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    // Method sederhana untuk simulasi
    public void tampilkanProfil() {
        System.out.println("User: " + this.nama);
    }
}