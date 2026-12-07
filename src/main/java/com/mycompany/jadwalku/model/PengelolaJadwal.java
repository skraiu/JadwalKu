package com.mycompany.jadwalku.model;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Mengelola kumpulan jadwal kuliah.
 */
public class PengelolaJadwal extends PengelolaKegiatan<JadwalKuliah> {
    private static final Comparator<JadwalKuliah> URUTAN_HARI_DAN_JAM =
            Comparator.comparing((JadwalKuliah jadwal) -> jadwal.getWaktu().getHari())
                    .thenComparing(jadwal -> jadwal.getWaktu().getJamMulai());

    /**
     * Menambah jadwal kuliah baru.
     *
     * @param mataKuliah nama mata kuliah
     * @param waktu waktu pelaksanaan
     * @param ruangan nama ruangan
     * @param dosen nama dosen
     * @return jadwal yang baru dibuat
     * @throws IllegalArgumentException jika ada data yang kosong
     */
    public JadwalKuliah tambahJadwal(String mataKuliah, WaktuKuliah waktu, String ruangan, String dosen) {
        JadwalKuliah jadwal = new JadwalKuliah(idBerikutnya(), mataKuliah, waktu, ruangan, dosen);
        simpan(jadwal);
        return jadwal;
    }

    /**
     * Mengambil semua jadwal, diurutkan menurut hari lalu jam mulai.
     *
     * @return daftar jadwal terurut
     */
    public List<JadwalKuliah> getDaftarUrut() {
        List<JadwalKuliah> hasil = new ArrayList<>(getDaftar());
        hasil.sort(URUTAN_HARI_DAN_JAM);
        return hasil;
    }

    /**
     * Mengambil jadwal pada hari tertentu, diurutkan menurut jam mulai.
     *
     * @param hari hari yang dicari
     * @return jadwal pada hari tersebut
     */
    public List<JadwalKuliah> jadwalPada(Hari hari) {
        List<JadwalKuliah> hasil = new ArrayList<>();
        for (JadwalKuliah jadwal : getDaftarUrut()) {
            if (jadwal.berlangsungPada(hari)) {
                hasil.add(jadwal);
            }
        }
        return hasil;
    }
}
