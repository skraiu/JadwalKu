package com.mycompany.jadwalku.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.List;
import org.junit.jupiter.api.Test;

/**
 * Pengujian class {@link PengelolaJadwal}, {@link WaktuKuliah}, dan {@link Hari}.
 */
public class PengelolaJadwalTest {
    private final PengelolaJadwal pengelola = new PengelolaJadwal();

    private WaktuKuliah waktu(Hari hari, String mulai, String selesai) {
        return new WaktuKuliah(hari, LocalTime.parse(mulai), LocalTime.parse(selesai));
    }

    @Test
    void daftarUrutMengurutkanHariLaluJam() {
        pengelola.tambahJadwal("Rabu Pagi", waktu(Hari.RABU, "08:00", "09:40"), "A1", "Dosen A");
        pengelola.tambahJadwal("Senin Siang", waktu(Hari.SENIN, "13:00", "14:40"), "A2", "Dosen B");
        pengelola.tambahJadwal("Senin Pagi", waktu(Hari.SENIN, "08:00", "09:40"), "A3", "Dosen C");

        List<JadwalKuliah> hasil = pengelola.getDaftarUrut();

        assertEquals("Senin Pagi", hasil.get(0).getMataKuliah());
        assertEquals("Senin Siang", hasil.get(1).getMataKuliah());
        assertEquals("Rabu Pagi", hasil.get(2).getMataKuliah());
    }

    @Test
    void jadwalPadaHanyaMengembalikanHariYangDicari() {
        pengelola.tambahJadwal("PBO", waktu(Hari.SENIN, "08:00", "09:40"), "Lab 1", "Dosen A");
        pengelola.tambahJadwal("Basis Data", waktu(Hari.SELASA, "08:00", "09:40"), "B2", "Dosen B");

        List<JadwalKuliah> hasil = pengelola.jadwalPada(Hari.SENIN);

        assertEquals(1, hasil.size());
        assertEquals("PBO", hasil.get(0).getMataKuliah());
    }

    @Test
    void jadwalPadaHariTanpaKuliahKosong() {
        pengelola.tambahJadwal("PBO", waktu(Hari.SENIN, "08:00", "09:40"), "Lab 1", "Dosen A");

        assertTrue(pengelola.jadwalPada(Hari.MINGGU).isEmpty());
    }

    @Test
    void hapusJadwalMenghilangkanJadwal() {
        JadwalKuliah jadwal = pengelola.tambahJadwal("PBO", waktu(Hari.SENIN, "08:00", "09:40"), "Lab 1", "Dosen A");

        assertTrue(pengelola.hapus(jadwal.getId()));
        assertTrue(pengelola.getDaftar().isEmpty());
    }

    @Test
    void jamSelesaiSebelumJamMulaiMelemparException() {
        assertThrows(IllegalArgumentException.class,
                () -> waktu(Hari.SENIN, "10:00", "08:00"));
    }

    @Test
    void jamSelesaiSamaDenganJamMulaiMelemparException() {
        assertThrows(IllegalArgumentException.class,
                () -> waktu(Hari.SENIN, "08:00", "08:00"));
    }

    @Test
    void ruanganKosongMelemparException() {
        WaktuKuliah waktuKuliah = waktu(Hari.SENIN, "08:00", "09:40");

        assertThrows(IllegalArgumentException.class,
                () -> pengelola.tambahJadwal("PBO", waktuKuliah, " ", "Dosen A"));
    }

    @Test
    void hariDariDayOfWeekSesuai() {
        assertEquals(Hari.SENIN, Hari.dari(DayOfWeek.MONDAY));
        assertEquals(Hari.MINGGU, Hari.dari(DayOfWeek.SUNDAY));
        assertEquals("Jumat", Hari.JUMAT.getLabel());
    }
}
