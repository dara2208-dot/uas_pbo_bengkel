package bengkel.model;

public abstract class Pelanggan {
    private int id;
    private String nama;
    private String noHp;

    public Pelanggan() { }

    public Pelanggan(int id, String nama, String noHp) {
        this.id = id;
        setNama(nama);
        setNoHp(noHp);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNama() { return nama; }
    public void setNama(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama pelanggan tidak boleh kosong");
        }
        this.nama = nama.trim();
    }

    public String getNoHp() { return noHp; }
    public void setNoHp(String noHp) {
        if (noHp == null || !noHp.matches("\\d{8,15}")) {
            throw new IllegalArgumentException("No HP harus 8-15 digit angka");
        }
        this.noHp = noHp;
    }

    // Diskon 0.0 sampai 1.0, ditentukan oleh subclass
    public abstract double getDiskon();

    // Jenis pelanggan untuk kolom "jenis" di database
    public abstract String getJenis();

    // Reguler tidak punya no member, Member meng-override method ini
    public String getNoMember() { return null; }

    // Overloading: nama sama, parameter berbeda
    public String info() {
        return info(" - ");
    }

    public String info(String pemisah) {
        return nama + pemisah + noHp;
    }

    @Override
    public String toString() {
        return nama + " (" + getJenis() + ")";
    }
}