package bengkel.model;

public class Petugas {
    private int id;
    private String username;
    private String password;
    private String nama;

    public Petugas() { }

    // Data dari database dipercaya, jadi diisi langsung
    public Petugas(int id, String username, String password, String nama) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.nama = nama;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) {
        if (username == null || !username.trim().matches("[A-Za-z0-9_]{3,30}")) {
            throw new IllegalArgumentException(
                    "Username 3-30 karakter, hanya huruf, angka, atau garis bawah");
        }
        this.username = username.trim();
    }

    public String getPassword() { return password; }
    public void setPassword(String password) {
        if (password == null || password.length() < 6) {
            throw new IllegalArgumentException("Password minimal 6 karakter");
        }
        this.password = password;
    }

    public String getNama() { return nama; }
    public void setNama(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama petugas tidak boleh kosong");
        }
        this.nama = nama.trim();
    }
}