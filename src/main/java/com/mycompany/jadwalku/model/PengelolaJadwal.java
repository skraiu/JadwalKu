package com.mycompany.jadwalku.model;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * @author sekarayumaheswari
 */
public class PengelolaJadwal extends PengelolaKegiatan<JadwalKuliah> {
    private static final long serialVersionUID = 1L;

    private static final Comparator<JadwalKuliah> URUTAN_HARI_DAN_JAM =
            Comparator.comparing((JadwalKuliah jadwal) -> jadwal.getWaktu().getHari())
                    .thenComparing(jadwal -> jadwal.getWaktu().getJamMulai());

    
    public JadwalKuliah tambahJadwal(String mataKuliah, WaktuKuliah waktu, String ruangan, String dosen) {
        JadwalKuliah jadwal = new JadwalKuliah(idBerikutnya(), mataKuliah, waktu, ruangan, dosen);
        simpan(jadwal);
        return jadwal;
    }

    
    public boolean ubahJadwal(int id, String mataKuliah, WaktuKuliah waktu, String ruangan, String dosen) {
        if (cariBerdasarkanId(id).isEmpty()) {
            return false;
        }
        return ganti(new JadwalKuliah(id, mataKuliah, waktu, ruangan, dosen));
    }

    
    public List<JadwalKuliah> getDaftarUrut() {
        List<JadwalKuliah> hasil = new ArrayList<>(getDaftar());
        hasil.sort(URUTAN_HARI_DAN_JAM);
        return hasil;
    }

    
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
