-- QUERY CEK SAJA (tidak mengubah database). Jalankan lewat phpMyAdmin setelah pengujian.
USE sinar_mart;
-- 1) Peran login
SELECT id, username, peran, aktif FROM pengguna ORDER BY id;
-- 2) Antrean pengiriman yang sudah sampai server harus punya satu baris per UUID.
SELECT kunci_idempoten, COUNT(*) jumlah FROM transaksi
 WHERE kunci_idempoten IS NOT NULL GROUP BY kunci_idempoten HAVING COUNT(*) > 1;
-- 3) Studi kasus: dua transaksi asli yang sudah ada pada dump. Tidak dihapus otomatis.
SELECT no_transaksi, kunci_idempoten, subtotal, diskon, total, status
FROM transaksi WHERE no_transaksi IN ('TRX-20261205-0007','TRX-20261205-0008') ORDER BY id;
-- 4) Penerimaan menunggu persetujuan tidak otomatis menambah stok.
SELECT p.no_faktur,p.status_verifikasi,d.kode_barang,d.jumlah_faktur,d.jumlah_baik,d.jumlah_rusak,b.stok
FROM penerimaan p JOIN detail_penerimaan d ON d.penerimaan_id=p.id JOIN barang b ON b.kode=d.kode_barang;
-- 5) Kasir hanya satu shift yang terbuka.
SELECT kasir_id,COUNT(*) shift_aktif FROM shift WHERE waktu_tutup IS NULL GROUP BY kasir_id;
-- 6) Stok di bawah minimum.
SELECT kode,nama,stok,stok_minimum FROM barang WHERE aktif=1 AND stok<stok_minimum;
