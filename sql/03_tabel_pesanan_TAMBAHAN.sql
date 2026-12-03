-- Tabel TAMBAHAN karena berkas sinar_mart.sql belum memiliki tabel pesanan.
-- Jalankan setelah 01_sinar_mart_ASLI.sql agar menu Pesanan Pemasok dapat menyimpan data.
USE sinar_mart;
CREATE TABLE IF NOT EXISTS pesanan_pemasok (
  id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  pemasok_id INT NOT NULL,
  kode_barang VARCHAR(20) NOT NULL,
  jumlah INT NOT NULL,
  status ENUM('dipesan','diterima','dibatalkan') NOT NULL DEFAULT 'dipesan',
  dibuat_oleh INT NOT NULL,
  dibuat_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (pemasok_id) REFERENCES pemasok(id),
  FOREIGN KEY (kode_barang) REFERENCES barang(kode),
  FOREIGN KEY (dibuat_oleh) REFERENCES pengguna(id),
  CHECK (jumlah > 0)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
