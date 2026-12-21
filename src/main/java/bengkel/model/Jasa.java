package bengkel.model;

public class Jasa extends ItemServis {
    public Jasa() { super(); }

    public Jasa(String kode, String nama, double harga, int stok) {
        super(kode, nama, harga, stok);
    }

    @Override
    public double hitungBiaya(int jumlah) {
        return getHarga();   // jasa: tarif tetap
    }

    @Override
    public boolean isMengurangiStok() { return false; }

    @Override
    public String getJenis() { return "JASA"; }
}