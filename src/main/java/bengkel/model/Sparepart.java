package bengkel.model;

public class Sparepart extends ItemServis {
    public Sparepart() { super(); }

    public Sparepart(String kode, String nama, double harga, int stok) {
        super(kode, nama, harga, stok);
    }

    @Override
    public double hitungBiaya(int jumlah) {
        return getHarga() * jumlah;   // sparepart: harga x jumlah
    }

    @Override
    public boolean isMengurangiStok() { return true; }

    @Override
    public String getJenis() { return "SPAREPART"; }
}