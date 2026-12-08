package com.mycompany.jadwalku.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/**
 * Mengelola kumpulan tugas, termasuk pengingat tenggat.
 */
public class PengelolaTugas extends PengelolaKegiatan<Tugas> {
    private static final long serialVersionUID = 1L;


    /**
     * Menambah tugas baru.
     *
     * @param mataKuliah nama mata kuliah
     * @param namaTugas nama tugas
     * @param tenggat tanggal tenggat
     * @return tugas yang baru dibuat
     * @throws IllegalArgumentException jika ada data yang kosong
     */
    public Tugas tambahTugas(String mataKuliah, String namaTugas, LocalDate tenggat) {
        Tugas tugas = new Tugas(idBerikutnya(), mataKuliah, namaTugas, tenggat);
        simpan(tugas);
        return tugas;
    }

    /**
     * Mengubah data tugas. Status selesai tugas dipertahankan.
     *
     * @param id id tugas yang diubah
     * @param mataKuliah nama mata kuliah baru
     * @param namaTugas nama tugas baru
     * @param tenggat tenggat baru
     * @return true jika tugas ditemukan dan diubah
     * @throws IllegalArgumentException jika ada data baru yang kosong (data lama tidak berubah)
     */
    public boolean ubahTugas(int id, String mataKuliah, String namaTugas, LocalDate tenggat) {
        Optional<Tugas> lama = cariBerdasarkanId(id);
        if (lama.isEmpty()) {
            return false;
        }
        Tugas baru = new Tugas(id, mataKuliah, namaTugas, tenggat);
        if (lama.get().isSelesai()) {
            baru.tandaiSelesai();
        }
        return ganti(baru);
    }

    /**
     * Menandai tugas sebagai selesai.
     *
     * @param id id tugas
     * @return true jika tugas ditemukan
     */
    public boolean tandaiSelesai(int id) {
        Optional<Tugas> tugas = cariBerdasarkanId(id);
        tugas.ifPresent(Tugas::tandaiSelesai);
        return tugas.isPresent();
    }

    /**
     * Mengambil semua tugas, tenggat terdekat di urutan pertama.
     *
     * @return daftar tugas terurut menurut tenggat
     */
    public List<Tugas> getDaftarUrutTenggat() {
        List<Tugas> hasil = new ArrayList<>(getDaftar());
        hasil.sort(Comparator.comparing(Tugas::getTenggat));
        return hasil;
    }

    /**
     * Menghitung tugas yang perlu segera diperhatikan (terlewat, hari ini, atau besok).
     *
     * @param hariIni tanggal acuan
     * @return jumlah tugas mendesak
     */
    public long hitungMendesak(LocalDate hariIni) {
        return getDaftar().stream()
                .filter(tugas -> tugas.getStatus(hariIni).isMendesak())
                .count();
    }
}
