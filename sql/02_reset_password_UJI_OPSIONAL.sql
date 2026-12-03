-- OPSIONAL hanya untuk akun UJI lokal (bukan password produksi)
-- Mengganti semua hash contoh agar dapat login dengan password: 123456
-- JANGAN jalankan pada data pengguna sungguhan.
USE sinar_mart;
UPDATE pengguna SET password_hash = SHA2('123456', 256)
WHERE username IN ('pemilik','rina','admin_gudang');
