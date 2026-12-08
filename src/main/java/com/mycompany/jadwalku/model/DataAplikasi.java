package com.mycompany.jadwalku.model;

import java.io.Serializable;

/**
 * Seluruh data aplikasi (tugas dan jadwal) yang disimpan ke berkas dan dimuat kembali.
 */
public class DataAplikasi implements Serializable {
    private static final long serialVersionUID = 1L;

    private final PengelolaTugas pengelolaTugas;
    private final PengelolaJadwal pengelolaJadwal;

    /**
     * Membungkus kedua pengelola menjadi satu kesatuan data.
     *
     * @param pengelolaTugas pengelola tugas
     * @param pengelolaJadwal pengelola jadwal
     */
    public DataAplikasi(PengelolaTugas pengelolaTugas, PengelolaJadwal pengelolaJadwal) {
        this.pengelolaTugas = pengelolaTugas;
        this.pengelolaJadwal = pengelolaJadwal;
    }

    /**
     * Mengambil pengelola tugas.
     *
     * @return pengelola tugas
     */
    public PengelolaTugas getPengelolaTugas() {
        return pengelolaTugas;
    }

    /**
     * Mengambil pengelola jadwal.
     *
     * @return pengelola jadwal
     */
    public PengelolaJadwal getPengelolaJadwal() {
        return pengelolaJadwal;
    }
}
