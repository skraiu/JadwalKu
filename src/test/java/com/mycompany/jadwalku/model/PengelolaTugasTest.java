package com.mycompany.jadwalku.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;

/**
 * Pengujian class {@link PengelolaTugas}: tambah, urutan, hapus, tandai selesai, dan pengingat.
 */
public class PengelolaTugasTest {
    private static final LocalDate HARI_INI = LocalDate.of(2026, 12, 7);

    private final PengelolaTugas pengelola = new PengelolaTugas();

    @Test
    void tambahTugasMemberiIdBerurutan() {
        Tugas pertama = pengelola.tambahTugas("PBO", "Kuis", HARI_INI);
        Tugas kedua = pengelola.tambahTugas("Basis Data", "Laporan", HARI_INI);

        assertEquals(1, pertama.getId());
        assertEquals(2, kedua.getId());
        assertEquals(2, pengelola.getDaftar().size());
    }

    @Test
    void tambahTugasTidakValidTidakMemakaiId() {
        assertThrows(IllegalArgumentException.class,
                () -> pengelola.tambahTugas("PBO", "", HARI_INI));

        Tugas tugas = pengelola.tambahTugas("PBO", "Kuis", HARI_INI);

        assertEquals(1, tugas.getId());
        assertEquals(1, pengelola.getDaftar().size());
    }

    @Test
    void daftarUrutTenggatMenaruhTenggatTerdekatDiAtas() {
        pengelola.tambahTugas("PBO", "Jauh", HARI_INI.plusDays(10));
        pengelola.tambahTugas("PBO", "Dekat", HARI_INI.plusDays(1));
        pengelola.tambahTugas("PBO", "Lewat", HARI_INI.minusDays(3));

        List<Tugas> hasil = pengelola.getDaftarUrutTenggat();

        assertEquals("Lewat", hasil.get(0).getNamaTugas());
        assertEquals("Dekat", hasil.get(1).getNamaTugas());
        assertEquals("Jauh", hasil.get(2).getNamaTugas());
    }

    @Test
    void hitungMendesakHanyaMenghitungTugasBelumSelesai() {
        pengelola.tambahTugas("PBO", "Lewat", HARI_INI.minusDays(1));
        pengelola.tambahTugas("PBO", "Hari ini", HARI_INI);
        pengelola.tambahTugas("PBO", "Besok", HARI_INI.plusDays(1));
        pengelola.tambahTugas("PBO", "Jauh", HARI_INI.plusDays(9));
        pengelola.tandaiSelesai(1);

        assertEquals(2, pengelola.hitungMendesak(HARI_INI));
    }

    @Test
    void hitungMendesakPadaDaftarKosongAdalahNol() {
        assertEquals(0, pengelola.hitungMendesak(HARI_INI));
    }

    @Test
    void tandaiSelesaiBerhasilUntukIdYangAda() {
        Tugas tugas = pengelola.tambahTugas("PBO", "Kuis", HARI_INI);

        assertTrue(pengelola.tandaiSelesai(tugas.getId()));
        assertTrue(tugas.isSelesai());
    }

    @Test
    void tandaiSelesaiGagalUntukIdYangTidakAda() {
        assertFalse(pengelola.tandaiSelesai(99));
    }

    @Test
    void hapusMenghilangkanTugasYangDipilih() {
        Tugas tugas = pengelola.tambahTugas("PBO", "Kuis", HARI_INI);

        assertTrue(pengelola.hapus(tugas.getId()));
        assertTrue(pengelola.getDaftar().isEmpty());
        assertFalse(pengelola.hapus(tugas.getId()));
    }

    @Test
    void ubahTugasMengubahDataDanMempertahankanId() {
        Tugas lama = pengelola.tambahTugas("PBO", "Kuis", HARI_INI);

        boolean berhasil = pengelola.ubahTugas(lama.getId(), "Basis Data", "Laporan", HARI_INI.plusDays(3));

        Tugas baru = pengelola.getDaftar().get(0);
        assertTrue(berhasil);
        assertEquals(lama.getId(), baru.getId());
        assertEquals("Basis Data", baru.getMataKuliah());
        assertEquals("Laporan", baru.getNamaTugas());
        assertEquals(HARI_INI.plusDays(3), baru.getTenggat());
        assertEquals(1, pengelola.getDaftar().size());
    }

    @Test
    void ubahTugasMempertahankanStatusSelesai() {
        Tugas lama = pengelola.tambahTugas("PBO", "Kuis", HARI_INI);
        pengelola.tandaiSelesai(lama.getId());

        pengelola.ubahTugas(lama.getId(), "PBO", "Kuis Revisi", HARI_INI);

        assertTrue(pengelola.getDaftar().get(0).isSelesai());
    }

    @Test
    void ubahTugasGagalUntukIdYangTidakAda() {
        assertFalse(pengelola.ubahTugas(99, "PBO", "Kuis", HARI_INI));
    }

    @Test
    void ubahTugasDenganDataKosongMelemparExceptionDanDataLamaUtuh() {
        Tugas lama = pengelola.tambahTugas("PBO", "Kuis", HARI_INI);

        assertThrows(IllegalArgumentException.class,
                () -> pengelola.ubahTugas(lama.getId(), "PBO", "", HARI_INI));

        assertEquals("Kuis", pengelola.getDaftar().get(0).getNamaTugas());
    }
}
