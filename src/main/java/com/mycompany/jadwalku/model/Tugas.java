package com.mycompany.jadwalku.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

/**
 * @author sekarayumaheswari
 */
public class Tugas extends Kegiatan {
    private static final long serialVersionUID = 1L;

    private static final DateTimeFormatter FORMAT_TANGGAL = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private static final long SISA_HARI_BESOK = 1;

    private final String namaTugas;
    private final LocalDate tenggat;
    private boolean selesai;

    
    public Tugas(int id, String mataKuliah, String namaTugas, LocalDate tenggat) {
        super(id, mataKuliah);
        this.namaTugas = validasiTeks(namaTugas, "Nama tugas");
        if (tenggat == null) {
            throw new IllegalArgumentException("Tenggat tidak boleh kosong.");
        }
        this.tenggat = tenggat;
    }

    
    public String getNamaTugas() {
        return namaTugas;
    }

    
    public LocalDate getTenggat() {
        return tenggat;
    }

    
    public String getTenggatTeks() {
        return tenggat.format(FORMAT_TANGGAL);
    }

   
    public boolean isSelesai() {
        return selesai;
    }

    
    public void tandaiSelesai() {
        this.selesai = true;
    }

    
    public long hitungSisaHari(LocalDate hariIni) {
        return ChronoUnit.DAYS.between(hariIni, tenggat);
    }

    
    public StatusTenggat getStatus(LocalDate hariIni) {
        if (selesai) {
            return StatusTenggat.SELESAI;
        }
        long sisa = hitungSisaHari(hariIni);
        if (sisa < 0) {
            return StatusTenggat.TERLEWAT;
        }
        if (sisa == 0) {
            return StatusTenggat.HARI_INI;
        }
        if (sisa == SISA_HARI_BESOK) {
            return StatusTenggat.BESOK;
        }
        return StatusTenggat.MENDATANG;
    }

    
    public String getKeterangan(LocalDate hariIni) {
        long sisa = hitungSisaHari(hariIni);
        switch (getStatus(hariIni)) {
            case SELESAI:
                return "SELESAI";
            case TERLEWAT:
                return "TERLEWAT " + Math.abs(sisa) + " hari";
            case HARI_INI:
                return "HARI INI";
            case BESOK:
                return "BESOK";
            default:
                return sisa + " hari lagi";
        }
    }

    
    public String tampilkanInfo(LocalDate hariIni) {
        return "[" + getId() + "] " + namaTugas + " (" + getMataKuliah() + ")"
                + " | Tenggat: " + getTenggatTeks()
                + " | " + getKeterangan(hariIni);
    }

    
    @Override
    public String tampilkanInfo() {
        return tampilkanInfo(LocalDate.now());
    }
}
