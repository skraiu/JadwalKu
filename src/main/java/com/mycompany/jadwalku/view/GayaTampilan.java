package com.mycompany.jadwalku.view;

/**
 * Kumpulan warna dan gaya CSS yang dipakai bersama oleh semua View,
 * supaya tidak ditulis berulang di tiap class.
 */
final class GayaTampilan {
    static final String WARNA_HEADER = "#1e3a8a";
    static final String WARNA_LATAR = "#f1f5f9";
    static final String WARNA_BIRU = "#2563eb";
    static final String WARNA_HIJAU = "#16a34a";
    static final String WARNA_MERAH = "#dc2626";
    static final String WARNA_ORANYE = "#d97706";
    static final String WARNA_ABU = "#64748b";

    static final String WARNA_TEKS_BIASA = "#0f172a";
    static final String WARNA_TEKS_SELESAI = "#94a3b8";
    static final String WARNA_TEKS_TERLEWAT = "#b91c1c";
    static final String WARNA_TEKS_MENDESAK = "#c2410c";

    static final String LATAR_BANNER_BAHAYA = "#fee2e2";
    static final String TEKS_BANNER_BAHAYA = "#b91c1c";
    static final String LATAR_BANNER_AMAN = "#dcfce7";
    static final String TEKS_BANNER_AMAN = "#166534";
    static final String LATAR_BANNER_INFO = "#dbeafe";
    static final String TEKS_BANNER_INFO = "#1e40af";

    static final int JARAK_BAGIAN = 14;
    static final int JARAK_TOMBOL = 10;
    static final int JARAK_FORM = 10;
    static final int LEBAR_INPUT = 460;
    static final int PADDING_HALAMAN = 20;

    static final String LATAR_HALAMAN = "-fx-background-color: " + WARNA_LATAR + ";";
    static final String INPUT =
            "-fx-background-radius: 6; -fx-border-radius: 6; -fx-border-color: #cbd5e1; -fx-padding: 7;";
    static final String LABEL_FORM = "-fx-font-weight: bold; -fx-text-fill: #334155;";
    static final String JUDUL_BAGIAN =
            "-fx-font-size: 15px; -fx-font-weight: bold; -fx-text-fill: " + WARNA_TEKS_BIASA + ";";
    static final String KARTU =
            "-fx-background-color: white; -fx-background-radius: 10; -fx-border-radius: 10; "
            + "-fx-border-color: #e2e8f0; -fx-padding: 16;";
    static final String DAFTAR =
            "-fx-background-radius: 8; -fx-border-radius: 8; -fx-border-color: #e2e8f0;";

    private GayaTampilan() {
    }

    /**
     * Membuat gaya tombol berwarna.
     *
     * @param warna kode warna latar tombol
     * @return teks gaya CSS
     */
    static String tombol(String warna) {
        return "-fx-background-color: " + warna + "; -fx-text-fill: white; -fx-font-weight: bold; "
                + "-fx-background-radius: 6; -fx-padding: 8 18 8 18; -fx-cursor: hand;";
    }

    /**
     * Membuat gaya banner pengingat.
     *
     * @param latar kode warna latar banner
     * @param teks kode warna teks banner
     * @return teks gaya CSS
     */
    static String banner(String latar, String teks) {
        return "-fx-background-color: " + latar + "; -fx-text-fill: " + teks + "; "
                + "-fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 12;";
    }

    /**
     * Membuat gaya teks sel pada daftar.
     *
     * @param warna kode warna teks
     * @param tebal true jika teks dicetak tebal
     * @return teks gaya CSS
     */
    static String sel(String warna, boolean tebal) {
        return "-fx-text-fill: " + warna + "; -fx-font-size: 14px; -fx-padding: 8;"
                + (tebal ? " -fx-font-weight: bold;" : "");
    }
}
