package com.mycompany.jadwalku.model;

import java.io.Serializable;
import java.time.LocalTime;

/**
 * Waktu pelaksanaan kuliah: hari, jam mulai, dan jam selesai.
 * Dibuat sebagai satu object agar parameter {@link JadwalKuliah} tidak terlalu banyak.
 */
public class WaktuKuliah implements Serializable {
    private static final long serialVersionUID = 1L;

    private final Hari hari;
    private final LocalTime jamMulai;
    private final LocalTime jamSelesai;

    /**
     * Membuat waktu kuliah.
     *
     * @param hari hari pelaksanaan, tidak boleh null
     * @param jamMulai jam mulai, tidak boleh null
     * @param jamSelesai jam selesai, tidak boleh null dan harus setelah jam mulai
     * @throws IllegalArgumentException jika ada data kosong atau jam selesai tidak setelah jam mulai
     */
    public WaktuKuliah(Hari hari, LocalTime jamMulai, LocalTime jamSelesai) {
        if (hari == null || jamMulai == null || jamSelesai == null) {
            throw new IllegalArgumentException("Hari, jam mulai, dan jam selesai wajib diisi.");
        }
        if (!jamSelesai.isAfter(jamMulai)) {
            throw new IllegalArgumentException("Jam selesai harus setelah jam mulai.");
        }
        this.hari = hari;
        this.jamMulai = jamMulai;
        this.jamSelesai = jamSelesai;
    }

    /**
     * Mengambil hari pelaksanaan.
     *
     * @return hari kuliah
     */
    public Hari getHari() {
        return hari;
    }

    /**
     * Mengambil jam mulai.
     *
     * @return jam mulai kuliah
     */
    public LocalTime getJamMulai() {
        return jamMulai;
    }

    /**
     * Mengambil jam selesai.
     *
     * @return jam selesai kuliah
     */
    public LocalTime getJamSelesai() {
        return jamSelesai;
    }

    /**
     * Membuat teks waktu kuliah.
     *
     * @return teks seperti "Senin, 08:00-10:30"
     */
    public String tampilkanInfo() {
        return hari + ", " + jamMulai + "-" + jamSelesai;
    }
}
