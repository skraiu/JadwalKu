package com.mycompany.jadwalku.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;


public abstract class PengelolaKegiatan<T extends Kegiatan> implements Serializable {
    private static final long serialVersionUID = 1L;

    private final ArrayList<T> daftar = new ArrayList<>();
    private int idBerikutnya = 1;

    
    protected int idBerikutnya() {
        return idBerikutnya;
    }

   
    protected void simpan(T kegiatan) {
        daftar.add(kegiatan);
        idBerikutnya++;
    }

    
    protected Optional<T> cariBerdasarkanId(int id) {
        return daftar.stream().filter(kegiatan -> kegiatan.getId() == id).findFirst();
    }

    
    protected boolean ganti(T pengganti) {
        boolean ditemukan = cariBerdasarkanId(pengganti.getId()).isPresent();
        daftar.replaceAll(kegiatan -> kegiatan.getId() == pengganti.getId() ? pengganti : kegiatan);
        return ditemukan;
    }

    
    public List<T> getDaftar() {
        return Collections.unmodifiableList(daftar);
    }

    
    public boolean hapus(int id) {
        return daftar.removeIf(kegiatan -> kegiatan.getId() == id);
    }
}
