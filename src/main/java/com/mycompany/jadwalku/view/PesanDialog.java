package com.mycompany.jadwalku.view;

import javafx.scene.control.Alert;


public final class PesanDialog {

    private PesanDialog() {
    }

   
    public static void tampilkanPeringatan(String judul, String pesan) {
        tampilkan(Alert.AlertType.WARNING, judul, pesan);
    }

    
    public static void tampilkanKesalahan(String judul, String pesan) {
        tampilkan(Alert.AlertType.ERROR, judul, pesan);
    }

    
    public static void tampilkanInfo(String judul, String pesan) {
        tampilkan(Alert.AlertType.INFORMATION, judul, pesan);
    }

  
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
