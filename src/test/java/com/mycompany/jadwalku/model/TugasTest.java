package com.mycompany.jadwalku.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;

/**
 * Pengujian class {@link Tugas}: status tenggat, keterangan, dan validasi data.
 */
public class TugasTest {
    private static final LocalDate HARI_INI = LocalDate.of(2026, 12, 7);

    private Tugas buatTugas(LocalDate tenggat) {
        return new Tugas(1, "Basis Data", "Laporan Praktikum", tenggat);
    }

    @Test
    void statusMendatangJikaTenggatLebihDariBesok() {
        Tugas tugas = buatTugas(HARI_INI.plusDays(5));

        assertEquals(StatusTenggat.MENDATANG, tugas.getStatus(HARI_INI));
        assertEquals(5, tugas.hitungSisaHari(HARI_INI));
        assertEquals("5 hari lagi", tugas.getKeterangan(HARI_INI));
    }

    @Test
    void statusBesokJikaTenggatSatuHariLagi() {
        Tugas tugas = buatTugas(HARI_INI.plusDays(1));

        assertEquals(StatusTenggat.BESOK, tugas.getStatus(HARI_INI));
        assertTrue(tugas.getStatus(HARI_INI).isMendesak());
    }

    @Test
    void statusHariIniJikaTenggatHariIni() {
        Tugas tugas = buatTugas(HARI_INI);

        assertEquals(StatusTenggat.HARI_INI, tugas.getStatus(HARI_INI));
        assertEquals("HARI INI", tugas.getKeterangan(HARI_INI));
    }

    @Test
    void statusTerlewatJikaTenggatSudahLewat() {
        Tugas tugas = buatTugas(HARI_INI.minusDays(2));

        assertEquals(StatusTenggat.TERLEWAT, tugas.getStatus(HARI_INI));
        assertEquals(-2, tugas.hitungSisaHari(HARI_INI));
        assertEquals("TERLEWAT 2 hari", tugas.getKeterangan(HARI_INI));
    }

    @Test
    void tugasSelesaiTidakLagiMendesak() {
        Tugas tugas = buatTugas(HARI_INI.minusDays(2));

        tugas.tandaiSelesai();

        assertTrue(tugas.isSelesai());
        assertEquals(StatusTenggat.SELESAI, tugas.getStatus(HARI_INI));
        assertFalse(tugas.getStatus(HARI_INI).isMendesak());
    }

    @Test
    void namaTugasKosongMelemparException() {
        assertThrows(IllegalArgumentException.class,
                () -> new Tugas(1, "Basis Data", "   ", HARI_INI));
    }

    @Test
    void mataKuliahKosongMelemparException() {
        assertThrows(IllegalArgumentException.class,
                () -> new Tugas(1, "", "Laporan", HARI_INI));
    }

    @Test
    void tenggatNullMelemparException() {
        IllegalArgumentException kesalahan = assertThrows(IllegalArgumentException.class,
                () -> new Tugas(1, "Basis Data", "Laporan", null));

        assertEquals("Tenggat tidak boleh kosong.", kesalahan.getMessage());
    }
}
