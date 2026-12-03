Driver JDBC tidak disertakan di ZIP.
Download MariaDB Connector/J (JAR) dari sumber resmi:
https://mariadb.org/connector-java/all-releases/
(versi stabil 3.5.11 per Desember 2026)

Nama file JAR HARUS diganti menjadi:
mariadb-java-client.jar

Taruh langsung dalam folder lib/ di proyek ini, lalu NetBeans -> Clean and Build.
Ant menggunakan semua file .jar di lib/ secara otomatis.
Jika ingin menjalankan JAR hasil build sendiri (java -jar), driver disalin ke dist/lib/.
