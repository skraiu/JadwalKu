package com.mycompany.jadwalku.model;

import java.io.Serializable;

/**
 * Induk dari semua kegiatan mahasiswa (jadwal kuliah dan tugas).
 * Menyimpan data yang dimiliki bersama, yaitu id dan mata kuliah.
 */
public abstract class Kegiatan implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int id;
    private final String mataKuliah;

    /**
     * Membuat kegiatan baru.
     *
     * @param id nomor unik kegiatan
     * @param mataKuliah nama mata kuliah, tidak boleh kosong
     * @throws IllegalArgumentException jika mata kuliah kosong
     */
    protected Kegiatan(int id, String mataKuliah) {
        this.id = id;
        this.mataKuliah = validasiTeks(mataKuliah, "Mata kuliah");
    }

    /**
     * Mengambil nomor unik kegiatan.
     *
     * @return id kegiatan
     */
    public int getId() {
        return id;
    }

    /**
     * Mengambil nama mata kuliah.
     *
     * @return nama mata kuliah
     */
    public String getMataKuliah() {
        return mataKuliah;
    }

    /**
     * Memeriksa bahwa sebuah teks tidak kosong.
     *
     * @param nilai teks yang diperiksa
     * @param namaKolom nama kolom yang dipakai pada pesan kesalahan
     * @return teks yang sudah dirapikan (tanpa spasi di awal dan akhir)
     * @throws IllegalArgumentException jika teks null atau kosong
     */
    protected static String validasiTeks(String nilai, String namaKolom) {
        if (nilai == null || nilai.isBlank()) {
            throw new IllegalArgumentException(namaKolom + " tidak boleh kosong.");
        }
        return nilai.trim();
    }

    /**
     * Memeriksa bahwa sebuah teks tidak kosong dan tidak mengandung angka.
     *
     * @param nilai teks yang diperiksa
     * @param namaKolom nama kolom yang dipakai pada pesan kesalahan
     * @return teks yang sudah dirapikan (tanpa spasi di awal dan akhir)
     * @throws IllegalArgumentException jika teks kosong atau mengandung angka
     */
    protected static String validasiNama(String nilai, String namaKolom) {
        String rapi = validasiTeks(nilai, namaKolom);
        if (rapi.chars().anyMatch(Character::isDigit)) {
            throw new IllegalArgumentException(namaKolom + " tidak boleh mengandung angka.");
        }
        return rapi;
    }

    /**
     * Membuat ringkasan kegiatan dalam satu baris teks.
     *
     * @return ringkasan kegiatan
     */
    public abstract String tampilkanInfo();

    /**
     * Teks yang ditampilkan pada daftar di antarmuka.
     *
     * @return ringkasan kegiatan
     */
    @Override
    public String toString() {
        return tampilkanInfo();
    }
}
