package com.mycompany.jadwalku;

import com.mycompany.jadwalku.controller.JadwalController;
import com.mycompany.jadwalku.controller.TugasController;
import com.mycompany.jadwalku.model.DataContoh;
import com.mycompany.jadwalku.model.PengelolaJadwal;
import com.mycompany.jadwalku.model.PengelolaTugas;
import com.mycompany.jadwalku.view.JadwalView;
import com.mycompany.jadwalku.view.MainView;
import com.mycompany.jadwalku.view.TugasView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Titik awal aplikasi JadwalKu. Class ini hanya merangkai Model, View, dan Controller
 * (arsitektur MVC), tanpa logika bisnis.
 */
public class App extends Application {
    private static final String JUDUL_JENDELA = "JadwalKu";
    private static final double LEBAR_JENDELA = 820;
    private static final double TINGGI_JENDELA = 720;

    /**
     * Membuat Model, View, dan Controller lalu menampilkan jendela.
     *
     * @param stage jendela utama JavaFX
     */
    @Override
    public void start(Stage stage) {
        PengelolaTugas modelTugas = new PengelolaTugas();
        PengelolaJadwal modelJadwal = new PengelolaJadwal();
        DataContoh.isi(modelTugas, modelJadwal);

        TugasView tugasView = new TugasView();
        JadwalView jadwalView = new JadwalView();
        new TugasController(modelTugas, tugasView);
        new JadwalController(modelJadwal, jadwalView);

        MainView mainView = new MainView(tugasView, jadwalView);
        stage.setTitle(JUDUL_JENDELA);
        stage.setScene(new Scene(mainView.getRoot(), LEBAR_JENDELA, TINGGI_JENDELA));
        stage.show();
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
