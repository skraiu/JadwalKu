package com.mycompany.jadwalku.model;

import java.io.Serializable;

/**
 * 
 * @author sekarayumaheswari
 */
public abstract class Kegiatan implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int id;
    private final String mataKuliah;

    
    protected Kegiatan(int id, String mataKuliah) {
        this.id = id;
        this.mataKuliah = validasiTeks(mataKuliah, "Mata kuliah");
    }

   
    public int getId() {
        return id;
    }

    
    public String getMataKuliah() {
        return mataKuliah;
    }

    
    protected static String validasiTeks(String nilai, String namaKolom) {
        if (nilai == null || nilai.isBlank()) {
            throw new IllegalArgumentException(namaKolom + " tidak boleh kosong.");
        }
        return nilai.trim();
    }

    
    protected static String validasiNama(String nilai, String namaKolom) {
        String rapi = validasiTeks(nilai, namaKolom);
        if (rapi.chars().anyMatch(Character::isDigit)) {
            throw new IllegalArgumentException(namaKolom + " tidak boleh mengandung angka.");
        }
        return rapi;
    }

    
    public abstract String tampilkanInfo();

   
    @Override
    public String toString() {
        return tampilkanInfo();
    }
}
