CREATE DATABASE IF NOT EXISTS parawisata;
USE parawisata;

CREATE TABLE IF NOT EXISTS wisata (
  KodeWisata VARCHAR(10)  NOT NULL,
  NamaWisata VARCHAR(100) NOT NULL,
  lokasi     VARCHAR(100) NOT NULL,
  harga      INT          NOT NULL,
  tahun      INT          NOT NULL,
  PRIMARY KEY (KodeWisata)
);

-- data contoh (boleh dihapus)
INSERT IGNORE INTO wisata (KodeWisata, NamaWisata, lokasi, harga, tahun) VALUES
('001', 'Pantai Indah',    'Kabupaten A', 10000, 2015),
('002', 'Air Terjun Biru', 'Kabupaten B', 15000, 2018),
('003', 'Bukit Sunrise',   'Kabupaten C',  5000, 2020);
