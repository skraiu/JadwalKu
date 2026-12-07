package com.mycompany.jadwalku.model;

/**
 * Status sebuah tugas jika dilihat dari tenggatnya.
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

    /**
     * Menunjukkan apakah status ini perlu segera diperhatikan.
     *
     * @return true jika tugas terlewat, jatuh tempo hari ini, atau besok
     */
    public boolean isMendesak() {
        return mendesak;
    }
}
