package com.mycompany.jadwalku.model;

import java.time.DayOfWeek;

/**
 * Nama hari dalam bahasa Indonesia yang dipakai pada jadwal kuliah.
 * Urutan konstanta (Senin sampai Minggu) dipakai untuk mengurutkan jadwal.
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

    /**
     * Mengambil nama hari dalam bahasa Indonesia.
     *
     * @return nama hari, misalnya "Senin"
     */
    public String getLabel() {
        return label;
    }

    /**
     * Mencari Hari yang sesuai dengan hari standar java.time.
     *
     * @param dayOfWeek hari menurut java.time
     * @return Hari yang sesuai
     * @throws IllegalArgumentException jika hari tidak dikenal
     */
    public static Hari dari(DayOfWeek dayOfWeek) {
        for (Hari hari : values()) {
            if (hari.dayOfWeek == dayOfWeek) {
                return hari;
            }
        }
        throw new IllegalArgumentException("Hari tidak dikenal: " + dayOfWeek);
    }

    /**
     * Teks yang ditampilkan pada pilihan hari di antarmuka.
     *
     * @return nama hari dalam bahasa Indonesia
     */
    @Override
    public String toString() {
        return label;
    }
}
