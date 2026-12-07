package com.mycompany.jadwalku.view;

import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Region;

/**
 * Pembantu menyusun form berbentuk tabel (label di kiri, isian di kanan),
 * dipakai bersama oleh halaman Tugas dan Jadwal Kuliah.
 */
final class BarisForm {

    private BarisForm() {
    }

    /**
     * Membuat form kosong dengan jarak antar baris dan kolom yang seragam.
     *
     * @return form kosong
     */
    static GridPane buatForm() {
        GridPane form = new GridPane();
        form.setHgap(GayaTampilan.JARAK_BAGIAN);
        form.setVgap(GayaTampilan.JARAK_FORM);
        return form;
    }

    /**
     * Menambah satu baris berisi label dan komponen isian.
     *
     * @param form form tujuan
     * @param baris nomor baris, dimulai dari 0
     * @param teksLabel teks label di sisi kiri
     * @param input komponen isian di sisi kanan
     */
    static void tambah(GridPane form, int baris, String teksLabel, Region input) {
        Label label = new Label(teksLabel);
        label.setStyle(GayaTampilan.LABEL_FORM);
        input.setStyle(GayaTampilan.INPUT);
        input.setPrefWidth(GayaTampilan.LEBAR_INPUT);
        form.add(label, 0, baris);
        form.add(input, 1, baris);
    }
}
