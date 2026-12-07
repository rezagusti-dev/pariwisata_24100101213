# pariwisata_24100101213
Aplikasi Pengelolaan Data Pariwisata
Aplikasi desktop sederhana berbasis Java Swing untuk mengelola data tempat wisata. Aplikasi ini menggunakan MySQL sebagai basis data dan MySQL Connector/J sebagai penghubung antara Java dengan database.
Fitur
- Menampilkan halaman utama aplikasi.
- Dibukanya formulir pengelolaan data wisata.
- Diterjemahkan dari data wisata
- Mengubah data wisata
- Menghapus data wisata
- Menampilkan daftar data wisata pada tabel.
- Mencegah penyimpanan data dengan KodeWisata yang sudah digunakan.
Teknologi yang Digunakan
- Java (sumber/target proyek: JDK 25)
- Java Swing
- NetBeans (proyek berbasis Ant)
- MySQL
- Konektor MySQL/J 26.10.0
Struktur Folder
parawisata_2410010213/
├── lib/
│   └── mysql-connector-j-26.10.0.jar
├── nbproject/
│   └── project.properties
├── sql/
│   └── parawisata.sql
├── src/
│   ├── crud/
│   │   └── crud.java
│   ├── frame/
│   │   ├── frameUtama.java
│   │   └── frameWisata.java
│   └── parawisata/
│       └── Parawisata.java
├── build.xml
├── manifest.mf
└── README.md
Persyaratan
Sebelum menjalankan aplikasi, siapkan:
1. JDK 25 atau versi yang sesuai dengan konfigurasi proyek.
2. Apache NetBeans yang mendukung proyek Java berbasis Ant.
3. MySQL Server, bisa melalui XAMPP atau Laragon.
4. Pastikan file MySQL Connector/J tersedia di folder lib/ (sudah disertakan dalam proyek).
Cara Instalasi dan Garis
1. Siapkan basis data
1. Jalankan MySQL melalui XAMPP atau Laragon.
2. Buka phpMyAdmin melalui browser.
3. Pilih menu Impor .
4. Pilih file sql/parawisata.sql dari folder proyek.
5. Jalankan proses impor
File SQL akan membuat database parawisata , tabel wisata , serta beberapa contoh data.
2. Buka proyek di NetBeans
1. Ekstrak file ZIP proyek.
2. Buka Apache NetBeans
3. Pilih File → Buka Proyek .
4. Pilih folder parawisata_2410010213 .
5. Tunggu sampai NetBeans selesai memuat proyek.
3. Periksa koneksi basis data
Pengaturan koneksi berada di:

src/crud/crud.java

Konfigurasi bawaan:
private String username = "root";
private String password = "";
private String urlDatabase = "jdbc:mysql://localhost:3306/parawisata";
Sesuaikan nama pengguna, kata sandi, host, atau port jika konfigurasi MySQL di komputer berbeda.
4. Jalankan aplikasi
1. Pastikan MySQL aktif dan database parawisata sudah dibuat.
2. Di NetBeans, klik kanan nama proyek.
3. Pilih Jalankan .
4. Proyek kelas utama adalah parawisata.Parawisata .
Struktur Basis Data
Basis data: parawisata

Tabel: wisata
Kolom	Tipe Data	Keterangan
KodeWisata	VARCHAR(10)	Kode unik wisata dan kunci utama
NamaWisata	VARCHAR(100)	Nama tempat wisata
lokasi	VARCHAR(100)	Lokasi tempat wisata
harga	INT	Harga tiket
tahun	INT	Tahun dibuka


Penggunaan Alur
1. Jalankan aplikasi hingga halaman utama tampil.
2. Klik tombol Formulir Wisata .
3. Isi kode wisata, nama wisata, lokasi, harga tiket, dan tahun dibuka.
4. Klik Simpan untuk menambahkan data.
5. Pilih salah satu baris pada tabel untuk melihat data yang akan dikelola.
6. Ubah isian lalu klik Ubah untuk memperbarui data.
7. Klik Hapus untuk menghapus data yang dipilih.
Pemecahan Masalah
- Koneksi database gagal: pastikan MySQL aktif, nama database benar, dan username/password sesuai.
- Database atau tabel belum ditemukan: impor ulang sql/parawisata.sql melalui phpMyAdmin.
- Driver MySQL tidak ditemukan: pastikan lib/mysql-connector-j-26.10.0.jar tetap ada dan terdaftar pada proyek Libraries.
- Proyek gagal dikompilasi karena versi Java: periksa JDK yang menggunakan NetBeans. Konfigurasi proyek saat ini menggunakan source dan target Java 25.
