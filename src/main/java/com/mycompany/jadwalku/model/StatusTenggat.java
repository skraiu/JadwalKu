package com.mycompany.jadwalku.model;

/**
 * @author sekarayumaheswari
 */
public enum StatusTenggat {
    SELESAI(false),
    TERLEWAT(true),
    HARI_INI(true),
    BESOK(true),
    MENDATANG(false);

    private final boolean mendesak;

    StatusTenggat(boolean mendesak) {
        this.mendesak = mendesak;
    }

    public boolean isMendesak() {
        return mendesak;
    }
}
