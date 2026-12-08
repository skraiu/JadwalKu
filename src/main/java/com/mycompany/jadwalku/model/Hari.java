package com.mycompany.jadwalku.model;

import java.time.DayOfWeek;

/**
 * 
 * @author sekarayumaheswari
 */
public enum Hari {
    SENIN("Senin", DayOfWeek.MONDAY),
    SELASA("Selasa", DayOfWeek.TUESDAY),
    RABU("Rabu", DayOfWeek.WEDNESDAY),
    KAMIS("Kamis", DayOfWeek.THURSDAY),
    JUMAT("Jumat", DayOfWeek.FRIDAY),
    SABTU("Sabtu", DayOfWeek.SATURDAY),
    MINGGU("Minggu", DayOfWeek.SUNDAY);

    private final String label;
    private final DayOfWeek dayOfWeek;

    Hari(String label, DayOfWeek dayOfWeek) {
        this.label = label;
        this.dayOfWeek = dayOfWeek;
    }

   
    public String getLabel() {
        return label;
    }

   
    public static Hari dari(DayOfWeek dayOfWeek) {
        for (Hari hari : values()) {
            if (hari.dayOfWeek == dayOfWeek) {
                return hari;
            }
        }
        throw new IllegalArgumentException("Hari tidak dikenal: " + dayOfWeek);
    }

    
    @Override
    public String toString() {
        return label;
    }
}
