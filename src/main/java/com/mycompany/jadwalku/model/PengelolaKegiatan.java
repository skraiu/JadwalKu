package com.mycompany.jadwalku.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * Induk pengelola kumpulan kegiatan. Menampung logika yang sama untuk
 * jadwal dan tugas (penyimpanan, pemberian id, pencarian, dan penghapusan)
 * agar tidak ditulis dua kali.
 *
 * @param <T> jenis kegiatan yang dikelola
 */
public abstract class PengelolaKegiatan<T extends Kegiatan> implements Serializable {
    private static final long serialVersionUID = 1L;

    private final ArrayList<T> daftar = new ArrayList<>();
    private int idBerikutnya = 1;

    /**
     * Mengambil id yang akan dipakai untuk kegiatan berikutnya.
     *
     * @return id berikutnya
     */
    protected int idBerikutnya() {
        return idBerikutnya;
    }

    /**
     * Menyimpan kegiatan baru dan menyiapkan id berikutnya.
     *
     * @param kegiatan kegiatan yang disimpan
     */
    protected void simpan(T kegiatan) {
        daftar.add(kegiatan);
        idBerikutnya++;
    }

    /**
     * Mencari kegiatan berdasarkan id.
     *
     * @param id id yang dicari
     * @return kegiatan yang ditemukan, atau kosong jika tidak ada
     */
    protected Optional<T> cariBerdasarkanId(int id) {
        return daftar.stream().filter(kegiatan -> kegiatan.getId() == id).findFirst();
    }

    /**
     * Mengganti kegiatan lama dengan kegiatan baru yang memiliki id yang sama.
     *
     * @param pengganti kegiatan baru
     * @return true jika kegiatan dengan id tersebut ditemukan dan diganti
     */
    protected boolean ganti(T pengganti) {
        boolean ditemukan = cariBerdasarkanId(pengganti.getId()).isPresent();
        daftar.replaceAll(kegiatan -> kegiatan.getId() == pengganti.getId() ? pengganti : kegiatan);
        return ditemukan;
    }

    /**
     * Mengambil seluruh kegiatan menurut urutan dimasukkan.
     *
     * @return daftar kegiatan yang tidak bisa diubah langsung
     */
    public List<T> getDaftar() {
        return Collections.unmodifiableList(daftar);
    }

    /**
     * Menghapus kegiatan berdasarkan id.
     *
     * @param id id kegiatan yang dihapus
     * @return true jika kegiatan ditemukan dan dihapus
     */
    public boolean hapus(int id) {
        return daftar.removeIf(kegiatan -> kegiatan.getId() == id);
    }
}
