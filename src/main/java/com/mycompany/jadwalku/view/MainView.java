package com.mycompany.jadwalku.view;

import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

/**
 * Tampilan utama aplikasi: header di atas dan dua tab (Tugas dan Jadwal Kuliah).
 */
public class MainView {
    private static final String STYLE_HEADER =
            "-fx-background-color: " + GayaTampilan.WARNA_HEADER + "; -fx-padding: 18 24 18 24;";
    private static final String STYLE_JUDUL = "-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: white;";
    private static final String STYLE_SUB_JUDUL = "-fx-font-size: 13px; -fx-text-fill: #cbd5e1;";
    private static final int JARAK_HEADER = 2;

    private final VBox root;

    /**
     * Menyusun jendela utama dari dua halaman.
     *
     * @param tugasView halaman Tugas
     * @param jadwalView halaman Jadwal Kuliah
     */
    public MainView(TugasView tugasView, JadwalView jadwalView) {
        TabPane tabPane = new TabPane(
                buatTab("Tugas", tugasView.getRoot()),
                buatTab("Jadwal Kuliah", jadwalView.getRoot()));
        VBox.setVgrow(tabPane, Priority.ALWAYS);
        root = new VBox(0, buatHeader(), tabPane);
    }

    private VBox buatHeader() {
        Label judul = new Label("JadwalKu");
        judul.setStyle(STYLE_JUDUL);
        Label subJudul = new Label("Jadwal kuliah dan pengingat tugas mahasiswa");
        subJudul.setStyle(STYLE_SUB_JUDUL);
        VBox header = new VBox(JARAK_HEADER, judul, subJudul);
        header.setStyle(STYLE_HEADER);
        return header;
    }

    private Tab buatTab(String judul, Node isi) {
        Tab tab = new Tab(judul, isi);
        tab.setClosable(false);
        return tab;
    }

    /**
     * Mengambil layout utama jendela untuk dipasang ke Scene.
     *
     * @return layout utama
     */
    public VBox getRoot() {
        return root;
    }
}
