package com.mycompany.jadwalku.model;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Membuat data contoh agar aplikasi tidak kosong saat pertama kali dibuka.
 */
public final class DataContoh {
    private static final long KEMARIN = -1;
    private static final long EMPAT_HARI_LAGI = 4;

    private DataContoh() {
    }

    /**
     * Membuat data aplikasi berisi tugas dan jadwal contoh.
     *
     * @return data contoh
     */
    public static DataAplikasi buat() {
        PengelolaTugas pengelolaTugas = new PengelolaTugas();
        PengelolaJadwal pengelolaJadwal = new PengelolaJadwal();
        LocalDate hariIni = LocalDate.now();
        isiTugas(pengelolaTugas, hariIni);
        isiJadwal(pengelolaJadwal, Hari.dari(hariIni.getDayOfWeek()));
        return new DataAplikasi(pengelolaTugas, pengelolaJadwal);
    }

    private static void isiTugas(PengelolaTugas pengelola, LocalDate hariIni) {
        pengelola.tambahTugas("Pemrograman Berorientasi Objek", "UAP Proyek Akhir", hariIni);
        pengelola.tambahTugas("Basis Data", "Latihan CRUD PHP", hariIni.plusDays(EMPAT_HARI_LAGI));
        pengelola.tambahTugas("Jaringan Komputer", "Laporan Router", hariIni.plusDays(KEMARIN));
    }

    private static void isiJadwal(PengelolaJadwal pengelola, Hari hariIni) {
        WaktuKuliah pagi = new WaktuKuliah(hariIni, LocalTime.parse("08:00"), LocalTime.parse("10:30"));
        WaktuKuliah siang = new WaktuKuliah(Hari.SELASA, LocalTime.parse("13:00"), LocalTime.parse("15:30"));
        pengelola.tambahJadwal("Pemrograman Berorientasi Objek", pagi, "Lab 1", "Dosen PBO");
        pengelola.tambahJadwal("Basis Data", siang, "B2", "Dosen Basis Data");
    }
}
