## Struktur project (seperti BiKantin dan BiGotTalent)

```
sinarmart/
  src/
    Koneksi/
      Koneksi.java          # JDBC MariaDB/MySQL
      CekKoneksi.java       # Tes koneksi database
    form/
      FormLogin.java + FormLogin.form
      FormKasir.java + FormKasir.form
      FormGudang.java + FormGudang.form
      FormPemilik.java + FormPemilik.form
      Main.java             # Menjalankan FormLogin
    sinarmart/
      Barang.java, Transaksi.java, DetailTransaksi.java, ...
      LoginService.java, SqlBackend.java, DemoStore.java, ...
  nbproject/                # Konfigurasi NetBeans Ant
  sql/                      # SQL bawaan dan tambahan
  database.properties       # Konfigurasi MySQL lokal, jangan upload password asli
```

**Catatan:** `FormLogin`, `FormKasir`, `FormGudang`, `FormPemilik` adalah JFrame Form dengan berkas `.java` **dan** `.form`, sehingga bisa dibuka pada tab **Design** NetBeans. `Main.java` hanya launcher; seperti project lama, kelas lain (Barang, Transaksi, Koneksi, dan layanan) tetap Java Class biasa karena bukan form dan diperlukan untuk OOP. Navigasi GUI tetap menggunakan tombol `JButton` dan `CardLayout`. Tidak ada perubahan skema database atau aturan bisnis dari versi sebelumnya.

---

# Sinar Mart POS — SAS PBTG | NetBeans 22

Proyek Java Swing **3 aktor (Pemilik, Admin Gudang, Kasir)**. Berasal dari revisi GUI Builder dengan **JButton + CardLayout**. Seluruh empat tampilan utama merupakan pasangan NetBeans `JFrame Form` **`.java` + `.form`**, pada package `form`. Logic OOP/repository merupakan Java Class biasa sebagaimana diwajibkan Tugas 1 (bukan kelas untuk membangun GUI secara dinamis).

> **Status:** source code berhasil dikompilasi dengan Ant dan 18 tes model/offline lulus, serta 4 form berhasil dibuat di Java Swing. Pengujian **langsung ke MariaDB pada komputer pengguna belum dilakukan**. Driver MariaDB JDBC tidak tersedia dalam lingkungan build sehingga **harus ditambahkan** sebelum koneksi nyata. Gunakan proyek sebagai bahan belajar, uji sendiri di komputer, dan siapkan bukti pekerjaan mandiri sesuai soal SAS.

## 1. Instalasi pertama (Windows + NetBeans 22 + XAMPP)

1. **Ekstrak ZIP**. Buka folder `sinarmart` melalui **File > Open Project** di NetBeans.
2. Buka XAMPP dan **Start MySQL**.
3. Di `http://localhost/phpmyadmin`, buat database baru `sinar_mart` (**utf8mb4**) lalu impor `sql/01_sinar_mart_ASLI.sql` (ini salinan file yang diunggah; tidak diubah).
4. Impor `sql/03_tabel_pesanan_TAMBAHAN.sql`, supaya menu Pesanan Pemasok menyimpan datanya. SQL asli belum mempunyai tabel ini.
5. Untuk pengujian lokal **jika password asli tidak diketahui**, boleh impor `sql/02_reset_password_UJI_OPSIONAL.sql` agar ketiga akun uji memakai password `123456`. **Jangan dipakai untuk deployment/akun sungguhan**; ubah sandi setelah demo.
6. Unduh file JAR **MariaDB Connector/J** dari <https://mariadb.org/connector-java/all-releases/>, simpan ke folder proyek `lib/`, dan **ganti nama filenya menjadi `mariadb-java-client.jar`**. Proyek tidak dapat mengakses MariaDB tanpa driver itu. NetBeans Ant build otomatis menambahkan semua JAR pada `lib/` ke runtime classpath.
7. Periksa `database.properties` di folder utama (default `jdbc:mariadb://127.0.0.1:3306/sinar_mart`, user `root`, password kosong seperti XAMPP standar). Jika punya kata sandi MySQL, isikan pada `db.password` **hanya pada komputer sendiri**.
8. NetBeans: **Clean and Build**, kemudian **Run Project (F6)**. Atau dari Terminal/Ant `ant db-check` untuk menguji sambungan; lalu `ant run` untuk membuka aplikasi.
9. Jika muncul **"No suitable driver"**, JAR belum ditemukan di `lib/` atau salah nama. Jika **"Access denied"**, periksa `database.properties`. Jika **"Unknown database sinar_mart"**, periksa langkah impor.

## 2. Login 3 aktor (berasal dari tabel pengguna)

| Peran | Username SQL | Sandi setelah SQL reset *opsional* |
|---|---|---|
| Pemilik | `pemilik` | `123456` |
| Admin Gudang | `admin_gudang` | `123456` |
| Kasir | `rina` | `123456` |

Login hanya menampilkan Username/Password; `LoginService` memvalidasi hash SHA-256 dari kolom `password_hash` dan mengarahkan otomatis sesuai `peran`. Akun nonaktif ditolak. Tidak ada login hardcoded. Hash SHA-256 dipakai **untuk mengikuti format database yang diberikan**, bukan rekomendasi keamanan produksi (untuk produksi gunakan hash ber-salt seperti Argon2/bcrypt).

## 3. Alur fitur berdasarkan soal PBTG

| Ketentuan | Implementasi |
|---|---|
| Tugas 1 — OOP | `Barang`, `DetailTransaksi`, `Transaksi`, `Pembayaran`+turunan, `Shift`, `Struk`, `AntreanKirim`, `LayananServer`; query SQL di `SqlBackend`, bukan event tombol |
| Tugas 2 — Logika | Diskon 5% hanya subtotal >100.000; tunai kurang ditolak; cek stok, shift tunggal, transaksi lunas immutable pada GUI; nomor `TRX-yyyymmdd-nnnn` |
| Tugas 3 — GUI | 4 JFrame Form (package `form`), navbar JButton+CardLayout, daftar barang, keranjang, pembayaran, riwayat, buka/tutup shift, pratinjau + simpan struk TXT |
| Tugas 4 — Offline | Saat Kasir sudah login dan shift aktif, tombol Offline memungkinkan transaksi dicatat pada `localdata/pending_<ID>.json`; saat kembali Online dikirim ulang memakai UUID yang **sama**; indeks UNIQUE pada `transaksi.kunci_idempoten` mencegah duplikat baru |
| P1 | Barang baru oleh Admin Gudang, harga jual & minimum oleh Pemilik; barang dinonaktifkan, bukan dihapus |
| P2 | Pesanan pemasok (memerlukan skrip tambahan), penerimaan jumlah baik/rusak dan status pembayaran, persetujuan Pemilik; stok bertambah **hanya saat disetujui**, sebesar jumlah baik |
| P3–P4 | Tunai, QRIS/Transfer (memerlukan konfirmasi), stok dan detail transaksi disimpan atomik dalam DB |
| P5 | Ajukan retur dengan nomor transaksi, maks. 2 hari, pilih uang kembali/tukar, status menunggu keputusan Pemilik; stok hanya kembali bila `layak_jual=1` |
| P6 | Shift dengan modal awal, uang fisik dan selisih; setelah ditutup, `terkunci=1`; Pemilik melihat ringkasan laporan |

**Catatan transparan:** laporan Pemilik pada GUI saat ini merupakan ringkasan transaksi dari database dan memiliki pilihan ringkas periode Hari ini/7 hari terakhir/Bulan ini melalui tombol Perbarui laporan, tetapi belum menyediakan laporan formal PDF. Pesanan Pemasok memakai tabel ekstensi karena tidak ada pada dump awal. Penyimpanan offline digunakan **setelah login dan shift aktif**; aplikasi belum mendukung login dari awal ketika database tidak dapat dihubungi. Nomor transaksi offline dibuat berurutan dari data terakhir yang dimuat, sehingga **perlu penanganan konflik jika dipakai beberapa terminal offline bersamaan**. Struk ditampilkan sekali setelah pembayaran; ketika sinkron ulang tidak dibuat struk otomatis. Pencetakan fisik ke printer belum diimplementasikan (pratinjau dan `.txt` tersedia sesuai Tugas 3).

## 4. Penting tentang data awal SQL yang diberikan

- Berkas SQL **belum membuat database**, jadi buat `sinar_mart` sebelum impor.
- Dump memuat dua transaksi dari kasus (2026-12-05) bernomor `TRX-20261205-0007` dan `...0008`, rinciannya identik. **Tidak dihapus**, karena itu bukti transaksi ganda pada kasus lama. Pencegahan UUID berlaku pada transaksi **baru**.
- Dump memiliki shift Rina masih terbuka tanggal **5 Desember 2026**, dan data retur tanggal 6 Desember 2026. Jika menguji sebelum tanggal tersebut, ini adalah data stimulus masa depan. Pakai salinan database uji ketika bereksperimen.
- Status `menunggu` pada penerimaan artinya **stok belum bertambah**; setelah Pemilik menyetujui, hanya `jumlah_baik` yang menambah stok. Retur rusak juga tidak boleh menambah stok.
- Kolom `kunci_idempoten` unik dalam SQL asli. Pengiriman baru menyimpan UUID sekali, dan `AntreanKirim` tidak membuat UUID baru saat retry.

## 5. Pengujian untuk bukti SAS

- `ant test` = **18 tes unit** tanpa membutuhkan database. Ini memeriksa perhitungan, validasi pembayaran, stok, struk, dan pemulihan transaksi dari berkas JSON.
- `ant db-check` = pemeriksaan **koneksi dan struktur database secara read-only**; membutuhkan driver JDBC, database aktif, dan konfigurasi benar.
- Jalankan alur manual dengan akun `rina`: buka shift (dump awal sudah memiliki shift aktif), pilih barang, transaksi tunai, simpan struk TXT, tekan **Offline**, buat transaksi lain, periksa `localdata/pending_2.json`, kembali **Online**, tekan sinkronisasi, kirim ulang sekali, lalu periksa query `sql/04_query_verifikasi_READONLY.sql`.
- Periksa pembelian **tepat Rp100.000** (tanpa diskon) dan **Rp100.001** (diskon 5%). Periksa nominal kurang, stok kurang, dan penolakan shift ganda.
- Jalankan alur Admin Gudang: catat penerimaan 24 air mineral (22 baik/2 rusak) lalu login Pemilik dan setujui. Stok hanya bertambah 22 setelah persetujuan. Saat pengujian, perhatikan bahwa dump sudah memuat satu penerimaan contoh **menunggu**; jangan sampai menyetujui dua kali tanpa maksud.
- Retur harus menyertakan nomor transaksi yang valid, dalam 2 hari terakhir, jumlah tidak melebihi pembelian, dan memerlukan persetujuan Pemilik.
- Tutup shift: uang fisik dibandingkan dengan modal awal + transaksi tunai pada shift; sistem menyimpan selisih tanpa menyembunyikannya.
- Ambil screenshot atau rekaman **dari pengujian di komputer sendiri**, lengkap dengan tabel hasil uji. Dokumen SAS terbaru juga meminta output aplikasi/source, dokumentasi GitHub, rekaman pembayaran lunas, dan LKPD.

## 6. Arsitektur penting untuk dilanjutkan

- `src/form/FormLogin.java` + `.form`: form login tanpa pilihan peran.
- `src/form/FormKasir.java` + `.form`: JButton navbar, keranjang, pembayaran, antrean, struk, shift.
- `src/form/FormGudang.java` + `.form`: data barang, stok, penerimaan, pesanan.
- `src/form/FormPemilik.java` + `.form`: harga, persetujuan, retur, ringkasan laporan.
- `src/sinarmart/SqlBackend.java`: SQL PreparedStatement dan transaksi atomik.
- `src/Koneksi/Koneksi.java`: pembaca `database.properties`.
- `src/sinarmart/DemoStore.java`: fasad aplikasi (nama disimpan agar kompatibel dengan JFrame Form lama, **bukan lagi data demo in-memory**).
- `src/sinarmart/LocalQueue.java`: JSON lokal per kasir, pemulihan UUID dan rincian transaksi.
- `src/sinarmart/LayananServer.java` + `AntreanKirim.java`: simulasi online/offline dan kirim ulang aman.

**Batas verifikasi:** Lingkungan pembuat tidak menjalankan server MariaDB dan tidak menyediakan JAR Connector/J; karena itu alur JDBC end-to-end, integrasi NetBeans Design pada Windows, dan uji koneksi nyata **belum diverifikasi langsung**. Build dan tes unit telah dijalankan, bukan bukti bahwa MySQL di komputer lain sudah terhubung.

**Keamanan:** gunakan akun, password, dan database contoh hanya untuk tugas lokal. Jangan mengunggah `database.properties` yang mengandung sandi asli atau `localdata/` berisi transaksi pribadi ke GitHub.

## Tipe tampilan NetBeans
- Semua tampilan GUI utama menggunakan **JFrame Form (GUI Builder)**: `LoginFrame.java` + `LoginFrame.form`, `KasirFrame.java` + `KasirFrame.form`, `GudangFrame.java` + `GudangFrame.form`, dan `PemilikFrame.java` + `PemilikFrame.form`.
- Buka NetBeans > Source Packages > `sinarmart` > salah satu `*Frame.java` > **Design** untuk menggeser komponen. File `.java` pada pasangan JFrame Form adalah kode yang dihasilkan/digunakan NetBeans, **bukan GUI Java Class biasa**.
- Kelas `Barang`, `Transaksi`, `Database`, dan kelas logika lain tetap berbentuk Java Class karena diwajibkan oleh implementasi OOP dalam soal PBTG.
- Nama proyek, folder proyek, dan JAR adalah **sinarmart**; file ZIP bernama **sinarmart.zip**.
