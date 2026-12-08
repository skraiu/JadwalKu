package com.mycompany.jadwalku.model;

import java.io.Serializable;
import java.time.LocalTime;

/**
 * 
 * @author sekarayumaheswari
 */
public class WaktuKuliah implements Serializable {
    private static final long serialVersionUID = 1L;

    private final Hari hari;
    private final LocalTime jamMulai;
    private final LocalTime jamSelesai;

    
    public WaktuKuliah(Hari hari, LocalTime jamMulai, LocalTime jamSelesai) {
        if (hari == null || jamMulai == null || jamSelesai == null) {
            throw new IllegalArgumentException("Hari, jam mulai, dan jam selesai wajib diisi.");
        }
        if (!jamSelesai.isAfter(jamMulai)) {
            throw new IllegalArgumentException("Jam selesai harus setelah jam mulai.");
        }
        this.hari = hari;
        this.jamMulai = jamMulai;
        this.jamSelesai = jamSelesai;
    }

    
    public Hari getHari() {
        return hari;
    }

    
    public LocalTime getJamMulai() {
        return jamMulai;
    }

    
    public LocalTime getJamSelesai() {
        return jamSelesai;
    }

    
    public String tampilkanInfo() {
        return hari + ", " + jamMulai + "-" + jamSelesai;
    }
}
