package bengkel.model;

public class DetailServis {
    private ItemServis item;
    private int jumlah;

    public DetailServis() { }

    public DetailServis(ItemServis item, int jumlah) {
        this.item = item;
        setJumlah(jumlah);
    }

    public ItemServis getItem() { return item; }
    public void setItem(ItemServis item) { this.item = item; }

    public int getJumlah() { return jumlah; }
    public void setJumlah(int jumlah) {
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah harus lebih dari 0");
        }
        this.jumlah = jumlah;
    }

    // Polymorphism: tidak perlu tahu Jasa atau Sparepart
    public double getSubtotal() {
        return item.hitungBiaya(jumlah);
    }
}