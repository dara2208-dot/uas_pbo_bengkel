package bengkel;

import bengkel.model.*;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Pelanggan p = new Member(1, "Budi", "081234567890", "MBR-001");   // upcasting
        Petugas petugas = new Petugas(1, "admin", "admin123", "Admin Bengkel");

        ItemServis ganti = new Jasa("JS-01", "Ganti Oli", 30000, 0);
        ItemServis oli = new Sparepart("SP-01", "Oli Mesin", 55000, 20);
        ItemServis kampas = new Sparepart("SP-02", "Kampas Rem", 40000, 15);

        Servis s = new Servis("SRV-001", LocalDate.now(), p, petugas);
        s.tambahDetail(new DetailServis(ganti, 1));
        s.tambahDetail(new DetailServis(oli, 2));
        s.tambahDetail(new DetailServis(kampas, 1));

        for (DetailServis d : s.getDetails()) {
            System.out.println(d.getItem().getNama() + " x" + d.getJumlah()
                    + " = " + d.getSubtotal());
        }
        System.out.println("Total       : " + s.getTotal());
        System.out.println("Diskon      : " + (p.getDiskon() * 100) + "%");
        System.out.println("Total bayar : " + s.getTotalBayar());
        System.out.println(p.info());
        System.out.println(p.info(" | "));   // overloading
    }
}