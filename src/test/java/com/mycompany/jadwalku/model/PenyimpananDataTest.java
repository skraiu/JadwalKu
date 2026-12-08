package com.mycompany.jadwalku.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Comparator;
import java.util.Optional;
import java.util.stream.Stream;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

/**
 * Pengujian {@link PenyimpananData}: data harus bisa disimpan lalu dimuat kembali.
 */
public class PenyimpananDataTest {
    private static final LocalDate HARI_INI = LocalDate.of(2026, 12, 7);

    private Path folderSementara;

    private Path lokasiBerkas() throws IOException {
        folderSementara = Files.createTempDirectory("jadwalku-tes");
        return folderSementara.resolve("data.dat");
    }

    @AfterEach
    void bersihkanFolderSementara() throws IOException {
        if (folderSementara == null) {
            return;
        }
        try (Stream<Path> isi = Files.walk(folderSementara)) {
            isi.sorted(Comparator.reverseOrder()).forEach(path -> path.toFile().delete());
        }
    }

    private DataAplikasi buatData() {
        PengelolaTugas tugas = new PengelolaTugas();
        PengelolaJadwal jadwal = new PengelolaJadwal();
        tugas.tambahTugas("PBO", "Kuis", HARI_INI);
        tugas.tambahTugas("Basis Data", "Laporan", HARI_INI.plusDays(3));
        tugas.tandaiSelesai(1);
        WaktuKuliah waktu = new WaktuKuliah(Hari.SENIN, LocalTime.parse("08:00"), LocalTime.parse("10:30"));
        jadwal.tambahJadwal("PBO", waktu, "Lab 1", "Dosen A");
        return new DataAplikasi(tugas, jadwal);
    }

    @Test
    void dataYangDisimpanDapatDimuatKembali() throws IOException {
        PenyimpananData penyimpanan = new PenyimpananData(lokasiBerkas());

        penyimpanan.simpan(buatData());
        DataAplikasi dimuat = penyimpanan.muat().get();

        assertEquals(2, dimuat.getPengelolaTugas().getDaftar().size());
        assertEquals("Kuis", dimuat.getPengelolaTugas().getDaftar().get(0).getNamaTugas());
        assertTrue(dimuat.getPengelolaTugas().getDaftar().get(0).isSelesai());
        assertFalse(dimuat.getPengelolaTugas().getDaftar().get(1).isSelesai());
        assertEquals(1, dimuat.getPengelolaJadwal().getDaftar().size());
        assertEquals("Dosen A", dimuat.getPengelolaJadwal().getDaftar().get(0).getDosen());
    }

    @Test
    void idBerikutnyaMelanjutkanSetelahDimuat() throws IOException {
        PenyimpananData penyimpanan = new PenyimpananData(lokasiBerkas());
        penyimpanan.simpan(buatData());

        DataAplikasi dimuat = penyimpanan.muat().get();
        Tugas baru = dimuat.getPengelolaTugas().tambahTugas("PBO", "Tugas Baru", HARI_INI);

        assertEquals(3, baru.getId());
    }

    @Test
    void muatTanpaBerkasMengembalikanKosong() throws IOException {
        PenyimpananData penyimpanan = new PenyimpananData(lokasiBerkas());

        Optional<DataAplikasi> hasil = penyimpanan.muat();

        assertFalse(hasil.isPresent());
    }

    @Test
    void berkasRusakMelemparIOException() throws IOException {
        Path berkas = lokasiBerkas();
        Files.writeString(berkas, "ini bukan data aplikasi");
        PenyimpananData penyimpanan = new PenyimpananData(berkas);

        assertThrows(IOException.class, penyimpanan::muat);
    }

    @Test
    void simpanMembuatFolderTujuanJikaBelumAda() throws IOException {
        Path berkas = lokasiBerkas().getParent().resolve("folder-baru").resolve("data.dat");
        PenyimpananData penyimpanan = new PenyimpananData(berkas);

        penyimpanan.simpan(buatData());

        assertTrue(Files.exists(berkas));
    }
}
