package com.mycompany.jadwalku.view;

import javafx.scene.control.Alert;

/**
 * Menampilkan pop-up pesan kepada pengguna.
 * Dibuat satu tempat agar View dan Controller tidak menulis kode pop-up berulang.
 */
public final class PesanDialog {

    private PesanDialog() {
    }

    /**
     * Menampilkan pop-up peringatan.
     *
     * @param judul judul pop-up
     * @param pesan isi pesan
     */
    public static void tampilkanPeringatan(String judul, String pesan) {
        tampilkan(Alert.AlertType.WARNING, judul, pesan);
    }

    /**
     * Menampilkan pop-up kesalahan.
     *
     * @param judul judul pop-up
     * @param pesan isi pesan
     */
    public static void tampilkanKesalahan(String judul, String pesan) {
        tampilkan(Alert.AlertType.ERROR, judul, pesan);
    }

    /**
     * Menampilkan pop-up informasi.
     *
     * @param judul judul pop-up
     * @param pesan isi pesan
     */
    public static void tampilkanInfo(String judul, String pesan) {
        tampilkan(Alert.AlertType.INFORMATION, judul, pesan);
    }

    /**
     * Menampilkan peringatan bahwa belum ada item yang dipilih pada daftar.
     *
     * @param namaItem nama jenis item, misalnya "tugas"
     */
    public static void tampilkanBelumDipilih(String namaItem) {
        tampilkanPeringatan("Belum ada yang dipilih",
                "Klik salah satu " + namaItem + " di daftar terlebih dahulu.");
    }

    private static void tampilkan(Alert.AlertType jenis, String judul, String pesan) {
        Alert alert = new Alert(jenis);
        alert.setTitle(judul);
        alert.setHeaderText(judul);
        alert.setContentText(pesan);
        alert.showAndWait();
    }
}
