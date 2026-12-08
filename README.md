# JadwalKu

Aplikasi desktop **JavaFX** untuk mencatat jadwal kuliah dan tugas, dengan pengingat tenggat.
Dibuat sebagai Ujian Akhir Praktikum (UAP) mata kuliah Pemrograman Berorientasi Objek,
S1 Sistem Informasi, Universitas Lampung (tema Smart City: *Smart Living*).

**Nama:** Sekar Ayu Maheswari (2557052006)

## Deskripsi Aplikasi

Mahasiswa sering lupa jadwal kuliah atau terlambat mengumpulkan tugas karena catatannya tersebar.
JadwalKu mengumpulkan keduanya dalam satu aplikasi dan memberi peringatan untuk tugas yang
**terlewat, jatuh tempo hari ini, atau besok**.

### Fitur
- **Tugas:** tambah, **edit**, tandai selesai, hapus; daftar diurutkan dari tenggat terdekat dengan warna sesuai status; banner pengingat tenggat.
- **Jadwal Kuliah:** tambah, **edit**, dan hapus; daftar diurutkan menurut hari dan jam; banner jadwal kuliah hari ini.
- **Penyimpanan data:** setiap perubahan otomatis disimpan ke berkas, dan dimuat kembali saat aplikasi dibuka (object serialization). Lokasi berkas: folder `JadwalKu` di folder rumah pengguna, file `data.dat`. Hapus folder itu untuk mengembalikan data awal.
- **Validasi:** kolom kosong, **nama dosen yang mengandung angka**, format tanggal (`dd-MM-yyyy`), format jam (`HH:mm`), dan jam selesai yang tidak setelah jam mulai ditolak dengan pop-up `Alert`.

### Cara Memakai Fitur Edit
1. Klik satu tugas atau jadwal pada daftar.
2. Klik **Edit Tugas** atau **Edit Jadwal**. Data muncul di form dan tombol berubah menjadi **Simpan Perubahan**.
3. Ubah isi form lalu klik **Simpan Perubahan**, atau klik **Batal Edit** untuk membatalkan.

## Struktur MVC

| Lapisan | Package | Tanggung jawab |
|---------|---------|----------------|
| **Model** | `com.mycompany.jadwalku.model` | Data, aturan bisnis, dan validasi. Tidak mengenal JavaFX. |
| **View** | `com.mycompany.jadwalku.view` | Komponen JavaFX (layout, form, tombol, daftar). Tanpa logika bisnis. |
| **Controller** | `com.mycompany.jadwalku.controller` | Menerima klik tombol, memanggil Model, memperbarui View, menangani eksepsi. |

`App.java` hanya merangkai Model, View, dan Controller.

```
src/
├── main/java/com/mycompany/jadwalku/
│   ├── App.java
│   ├── model/        Kegiatan, Tugas, JadwalKuliah, WaktuKuliah, Hari, StatusTenggat,
│   │                 PengelolaKegiatan, PengelolaTugas, PengelolaJadwal,
│   │                 DataAplikasi, PenyimpananData, DataContoh
│   ├── view/         MainView, TugasView, JadwalView, PesanDialog, BarisForm, GayaTampilan
│   └── controller/   TugasController, JadwalController
└── test/java/com/mycompany/jadwalku/model/
    ├── TugasTest.java
    ├── PengelolaTugasTest.java
    ├── PengelolaJadwalTest.java
    └── PenyimpananDataTest.java
```

### Konsep PBO yang diterapkan
- **Encapsulation:** semua atribut `private`, diakses lewat getter.
- **Inheritance:** `Tugas` dan `JadwalKuliah` mewarisi `Kegiatan`; `PengelolaTugas` dan `PengelolaJadwal` mewarisi `PengelolaKegiatan`.
- **Polymorphism:** `tampilkanInfo()` ditulis ulang (override) di tiap subclass.
- **Abstraction:** `Kegiatan` dan `PengelolaKegiatan` adalah class abstrak.
- **Penanganan eksepsi:** `IllegalArgumentException` dari Model dan `DateTimeParseException` ditangkap di Controller; `IOException` saat membaca atau menulis berkas ditangani di `App`.
- **File I/O dan serialization:** `PenyimpananData` menyimpan dan memuat object `DataAplikasi` (class model implements `Serializable`).

## Cara Menjalankan

Prasyarat: JDK 17 atau lebih baru dan Maven (sudah termasuk di NetBeans).

```
mvn javafx:run
```

Di NetBeans: klik kanan proyek lalu **Run**.

## Cara Menjalankan Pengujian

Pengujian memakai **JUnit 5** dengan pola Arrange-Act-Assert pada lapisan Model
(skenario normal, kasus batas, dan exception), termasuk pengujian validasi dosen, edit data, serta simpan dan muat berkas.

```
mvn test
```

Di NetBeans: klik kanan proyek lalu **Test**.

## Catatan Refactoring dan Code Review

Hasil review kode dari versi sebelumnya (program terminal dan GUI satu file) dan perbaikannya:

| Temuan (code smell) | Perbaikan |
|---------------------|-----------|
| God Class: satu class `App` mengurus tampilan, data, dan validasi | Dipecah menjadi Model, View, dan Controller |
| Long Parameter List: `tambahJadwal` menerima 6 parameter | Hari dan jam dibungkus menjadi object `WaktuKuliah` (4 parameter) |
| Duplicated Code: logika hapus dan pencarian id ditulis dua kali | Dipindah ke `PengelolaKegiatan` |
| Magic number dan magic string | Diganti konstanta bernama dan enum (`Hari`, `StatusTenggat`) |
| Dead Code: program menu terminal, method cetak di Model, setter yang tidak dipakai | Dihapus |
| Duplicated Code: kode pop-up dan penyusunan form diulang | Dipusatkan di `PesanDialog` dan `BarisForm` |
