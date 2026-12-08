package com.mycompany.jadwalku.model;

/**
 * Jadwal kuliah. Mewarisi id dan mata kuliah dari {@link Kegiatan}.
 */
public class JadwalKuliah extends Kegiatan {
    private static final long serialVersionUID = 1L;

    private final WaktuKuliah waktu;
    private final String ruangan;
    private final String dosen;

    /**
     * Membuat jadwal kuliah baru.
     *
     * @param id nomor unik jadwal
     * @param mataKuliah nama mata kuliah, tidak boleh kosong
     * @param waktu waktu pelaksanaan, tidak boleh null
     * @param ruangan nama ruangan, tidak boleh kosong
     * @param dosen nama dosen, tidak boleh kosong
     * @throws IllegalArgumentException jika ada data yang kosong atau nama dosen mengandung angka
     */
    public JadwalKuliah(int id, String mataKuliah, WaktuKuliah waktu, String ruangan, String dosen) {
        super(id, mataKuliah);
        if (waktu == null) {
            throw new IllegalArgumentException("Waktu kuliah tidak boleh kosong.");
        }
        this.waktu = waktu;
        this.ruangan = validasiTeks(ruangan, "Ruangan");
        this.dosen = validasiNama(dosen, "Dosen");
    }

    /**
     * Mengambil waktu pelaksanaan kuliah.
     *
     * @return waktu kuliah
     */
    public WaktuKuliah getWaktu() {
        return waktu;
    }

    /**
     * Mengambil nama ruangan.
     *
     * @return nama ruangan
     */
    public String getRuangan() {
        return ruangan;
    }

    /**
     * Mengambil nama dosen.
     *
     * @return nama dosen
     */
    public String getDosen() {
        return dosen;
    }

    /**
     * Memeriksa apakah kuliah ini berlangsung pada hari tertentu.
     *
     * @param hari hari yang diperiksa
     * @return true jika kuliah berlangsung pada hari tersebut
     */
    public boolean berlangsungPada(Hari hari) {
        return waktu.getHari() == hari;
    }

    /**
     * Membuat ringkasan jadwal dalam satu baris.
     *
     * @return ringkasan jadwal
     */
    @Override
    public String tampilkanInfo() {
        return "[" + getId() + "] " + getMataKuliah()
                + " | " + waktu.tampilkanInfo()
                + " | Ruang " + ruangan
                + " | " + dosen;
    }
}
