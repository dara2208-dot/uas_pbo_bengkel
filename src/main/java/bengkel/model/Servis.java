package bengkel.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Servis {
    private String no;
    private LocalDate tanggal;
    private String status;
    private Pelanggan pelanggan;   // aggregation
    private Petugas petugas;       // association
    private final List<DetailServis> details = new ArrayList<>();   // composition

    public Servis() { }

    public Servis(String no, LocalDate tanggal, Pelanggan pelanggan, Petugas petugas) {
        this.no = no;
        this.tanggal = tanggal;
        this.pelanggan = pelanggan;
        this.petugas = petugas;
        this.status = "PROSES";
    }

    public void tambahDetail(DetailServis d) { details.add(d); }

    public double getTotal() {
        double total = 0;
        for (DetailServis d : details) {
            total += d.getSubtotal();
        }
        return total;
    }

    public double getTotalBayar() {
        return getTotal() * (1 - pelanggan.getDiskon());
    }

    public String getNo() { return no; }
    public void setNo(String no) { this.no = no; }
    public LocalDate getTanggal() { return tanggal; }
    public void setTanggal(LocalDate tanggal) { this.tanggal = tanggal; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Pelanggan getPelanggan() { return pelanggan; }
    public void setPelanggan(Pelanggan pelanggan) { this.pelanggan = pelanggan; }
    public Petugas getPetugas() { return petugas; }
    public void setPetugas(Petugas petugas) { this.petugas = petugas; }
    public List<DetailServis> getDetails() { return details; }
}