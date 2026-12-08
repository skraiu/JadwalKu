package com.mycompany.jadwalku;

import com.mycompany.jadwalku.controller.JadwalController;
import com.mycompany.jadwalku.controller.TugasController;
import com.mycompany.jadwalku.model.DataAplikasi;
import com.mycompany.jadwalku.model.DataContoh;
import com.mycompany.jadwalku.model.PenyimpananData;
import com.mycompany.jadwalku.view.JadwalView;
import com.mycompany.jadwalku.view.MainView;
import com.mycompany.jadwalku.view.PesanDialog;
import com.mycompany.jadwalku.view.TugasView;
import java.io.IOException;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Titik awal aplikasi JadwalKu. Class ini hanya merangkai Model, View, dan Controller
 * (arsitektur MVC), tanpa logika bisnis.
 */
public class App extends Application {
    private static final String JUDUL_JENDELA = "JadwalKu";
    private static final double LEBAR_JENDELA = 900;
    private static final double TINGGI_JENDELA = 720;

    private PenyimpananData penyimpanan;
    private DataAplikasi data;

    /**
     * Memuat data tersimpan, membuat View dan Controller, lalu menampilkan jendela.
     *
     * @param stage jendela utama JavaFX
     */
    @Override
    public void start(Stage stage) {
        penyimpanan = new PenyimpananData(PenyimpananData.lokasiBawaan());
        data = muatData();

        TugasView tugasView = new TugasView();
        JadwalView jadwalView = new JadwalView();
        new TugasController(data.getPengelolaTugas(), tugasView, this::simpanData);
        new JadwalController(data.getPengelolaJadwal(), jadwalView, this::simpanData);

        MainView mainView = new MainView(tugasView, jadwalView);
        stage.setTitle(JUDUL_JENDELA);
        stage.setScene(new Scene(mainView.getRoot(), LEBAR_JENDELA, TINGGI_JENDELA));
        stage.show();
    }

    private DataAplikasi muatData() {
        try {
            return penyimpanan.muat().orElseGet(DataContoh::buat);
        } catch (IOException e) {
            PesanDialog.tampilkanPeringatan("Data lama tidak terbaca",
                    "Aplikasi dimulai dengan data contoh. " + e.getMessage());
            return DataContoh.buat();
        }
    }

    private void simpanData() {
        try {
            penyimpanan.simpan(data);
        } catch (IOException e) {
            PesanDialog.tampilkanKesalahan("Gagal menyimpan data", e.getMessage());
        }
    }

    /**
     * Menjalankan aplikasi JavaFX.
     *
     * @param args argumen baris perintah (tidak dipakai)
     */
    public static void main(String[] args) {
        launch(args);
    }
}
