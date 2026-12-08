package com.mycompany.jadwalku.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

/**
 * Tugas kuliah dengan tenggat. Mewarisi id dan mata kuliah dari {@link Kegiatan}.
 */
public class Tugas extends Kegiatan {
    private static final long serialVersionUID = 1L;

    private static final DateTimeFormatter FORMAT_TANGGAL = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private static final long SISA_HARI_BESOK = 1;

    private final String namaTugas;
    private final LocalDate tenggat;
    private boolean selesai;

    /**
     * Membuat tugas baru yang belum selesai.
     *
     * @param id nomor unik tugas
     * @param mataKuliah nama mata kuliah, tidak boleh kosong
     * @param namaTugas nama tugas, tidak boleh kosong
     * @param tenggat tanggal tenggat, tidak boleh null
     * @throws IllegalArgumentException jika ada data yang kosong
     */
    public Tugas(int id, String mataKuliah, String namaTugas, LocalDate tenggat) {
        super(id, mataKuliah);
        this.namaTugas = validasiTeks(namaTugas, "Nama tugas");
        if (tenggat == null) {
            throw new IllegalArgumentException("Tenggat tidak boleh kosong.");
        }
        this.tenggat = tenggat;
    }

    /**
     * Mengambil nama tugas.
     *
     * @return nama tugas
     */
    public String getNamaTugas() {
        return namaTugas;
    }

    /**
     * Mengambil tanggal tenggat.
     *
     * @return tanggal tenggat
     */
    public LocalDate getTenggat() {
        return tenggat;
    }

    /**
     * Mengambil tenggat dalam bentuk teks.
     *
     * @return tenggat berformat dd-MM-yyyy
     */
    public String getTenggatTeks() {
        return tenggat.format(FORMAT_TANGGAL);
    }

    /**
     * Menunjukkan apakah tugas sudah selesai.
     *
     * @return true jika sudah ditandai selesai
     */
    public boolean isSelesai() {
        return selesai;
    }

    /**
     * Menandai tugas sebagai selesai.
     */
    public void tandaiSelesai() {
        this.selesai = true;
    }

    /**
     * Menghitung sisa hari sampai tenggat.
     *
     * @param hariIni tanggal acuan
     * @return jumlah hari menuju tenggat, bernilai negatif jika sudah lewat
     */
    public long hitungSisaHari(LocalDate hariIni) {
        return ChronoUnit.DAYS.between(hariIni, tenggat);
    }

    /**
     * Menentukan status tugas berdasarkan tenggatnya.
     *
     * @param hariIni tanggal acuan
     * @return status tenggat tugas
     */
    public StatusTenggat getStatus(LocalDate hariIni) {
        if (selesai) {
            return StatusTenggat.SELESAI;
        }
        long sisa = hitungSisaHari(hariIni);
        if (sisa < 0) {
            return StatusTenggat.TERLEWAT;
        }
        if (sisa == 0) {
            return StatusTenggat.HARI_INI;
        }
        if (sisa == SISA_HARI_BESOK) {
            return StatusTenggat.BESOK;
        }
        return StatusTenggat.MENDATANG;
    }

    /**
     * Membuat keterangan tenggat dalam bentuk teks.
     *
     * @param hariIni tanggal acuan
     * @return teks seperti "BESOK", "TERLEWAT 2 hari", atau "5 hari lagi"
     */
    public String getKeterangan(LocalDate hariIni) {
        long sisa = hitungSisaHari(hariIni);
        switch (getStatus(hariIni)) {
            case SELESAI:
                return "SELESAI";
            case TERLEWAT:
                return "TERLEWAT " + Math.abs(sisa) + " hari";
            case HARI_INI:
                return "HARI INI";
            case BESOK:
                return "BESOK";
            default:
                return sisa + " hari lagi";
        }
    }

    /**
     * Membuat ringkasan tugas dengan tanggal acuan tertentu.
     *
     * @param hariIni tanggal acuan
     * @return ringkasan satu baris
     */
    public String tampilkanInfo(LocalDate hariIni) {
        return "[" + getId() + "] " + namaTugas + " (" + getMataKuliah() + ")"
                + " | Tenggat: " + getTenggatTeks()
                + " | " + getKeterangan(hariIni);
    }

    /**
     * Membuat ringkasan tugas dengan tanggal hari ini sebagai acuan.
     *
     * @return ringkasan satu baris
     */
    @Override
    public String tampilkanInfo() {
        return tampilkanInfo(LocalDate.now());
    }
}
