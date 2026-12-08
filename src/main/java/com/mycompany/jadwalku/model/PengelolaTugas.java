package com.mycompany.jadwalku.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/**
 * @author sekarayumaheswari
 */
public class PengelolaTugas extends PengelolaKegiatan<Tugas> {
    private static final long serialVersionUID = 1L;


    
    public Tugas tambahTugas(String mataKuliah, String namaTugas, LocalDate tenggat) {
        Tugas tugas = new Tugas(idBerikutnya(), mataKuliah, namaTugas, tenggat);
        simpan(tugas);
        return tugas;
    }

    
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

    
    public boolean tandaiSelesai(int id) {
        Optional<Tugas> tugas = cariBerdasarkanId(id);
        tugas.ifPresent(Tugas::tandaiSelesai);
        return tugas.isPresent();
    }

    
    public List<Tugas> getDaftarUrutTenggat() {
        List<Tugas> hasil = new ArrayList<>(getDaftar());
        hasil.sort(Comparator.comparing(Tugas::getTenggat));
        return hasil;
    }

    
    public long hitungMendesak(LocalDate hariIni) {
        return getDaftar().stream()
                .filter(tugas -> tugas.getStatus(hariIni).isMendesak())
                .count();
    }
}
