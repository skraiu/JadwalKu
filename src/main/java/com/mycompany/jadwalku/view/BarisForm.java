package com.mycompany.jadwalku.view;

import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Region;

/**
 *
 * @author sekarayumaheswari
 */
final class BarisForm {

    private BarisForm() {
    }

    
    static GridPane buatForm() {
        GridPane form = new GridPane();
        form.setHgap(GayaTampilan.JARAK_BAGIAN);
        form.setVgap(GayaTampilan.JARAK_FORM);
        return form;
    }

    
    static void tambah(GridPane form, int baris, String teksLabel, Region input) {
        Label label = new Label(teksLabel);
        label.setStyle(GayaTampilan.LABEL_FORM);
        input.setStyle(GayaTampilan.INPUT);
        input.setPrefWidth(GayaTampilan.LEBAR_INPUT);
        form.add(label, 0, baris);
        form.add(input, 1, baris);
    }
}
