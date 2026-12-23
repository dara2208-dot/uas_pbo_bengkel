# SIBengkel - Sistem Informasi Bengkel Servis Motor

Tugas UAS Praktek Pemrograman Berorientasi Objek (SOB213), varian digit NIM 8.

## Kebutuhan
- JDK 17 atau lebih baru
- Maven (atau Extension Pack for Java di VS Code)
- MySQL 8 atau MariaDB (contoh: XAMPP)

## Konfigurasi database
1. Nyalakan MySQL.
2. Impor `sql/bengkel.sql` (lewat phpMyAdmin tab Import, atau `mysql -u root < sql/bengkel.sql`).
3. Salin `db.properties.example` menjadi `db.properties`, lalu sesuaikan `db.user` dan `db.password`.

## Menjalankan
- VS Code: buka `src/main/java/bengkel/Main.java`, klik Run.
- Terminal: `mvn compile exec:java -Dexec.mainClass=bengkel.Main`

## Login
Username `admin`, password `admin123`.

## Struktur
`model` (class data), `dao` (akses MySQL), `service` (aturan bisnis dan transaksi),
`view` (form Swing), `util` (koneksi dan PDF). Laporan PDF tersimpan di folder `laporan/`.
