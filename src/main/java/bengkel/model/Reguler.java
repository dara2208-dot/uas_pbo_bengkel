package bengkel.model;

public class Reguler extends Pelanggan {
    public Reguler() { super(); }

    public Reguler(int id, String nama, String noHp) {
        super(id, nama, noHp);
    }

    @Override
    public double getDiskon() { return 0.0; }

    @Override
    public String getJenis() { return "REGULER"; }
}