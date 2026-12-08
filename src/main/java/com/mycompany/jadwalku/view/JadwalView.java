package com.mycompany.jadwalku.view;

import com.mycompany.jadwalku.model.Hari;
import com.mycompany.jadwalku.model.JadwalKuliah;
import java.util.List;
import java.util.stream.Collectors;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

/**
 * Tampilan halaman Jadwal Kuliah. Hanya mengatur komponen dan teks di layar;
 * semua aturan dan perhitungan ada di Model.
 */
public final class JadwalView {
    private static final String TEKS_TOMBOL_TAMBAH = "Tambah Jadwal";
    private static final String TEKS_TOMBOL_SIMPAN = "Simpan Perubahan";

    private final TextField tfMataKuliah = new TextField();
    private final ComboBox<Hari> cbHari = new ComboBox<>();
    private final TextField tfJamMulai = new TextField();
    private final TextField tfJamSelesai = new TextField();
    private final TextField tfRuangan = new TextField();
    private final TextField tfDosen = new TextField();
    private final Button btnSimpan = new Button(TEKS_TOMBOL_TAMBAH);
    private final Button btnBatal = new Button("Batal Edit");
    private final Button btnEdit = new Button("Edit Jadwal");
    private final Button btnHapus = new Button("Hapus Jadwal");
    private final Label labelHariIni = new Label();
    private final ListView<JadwalKuliah> listJadwal = new ListView<>();
    private final VBox root;

    /**
     * Menyusun seluruh komponen halaman Jadwal Kuliah.
     */
    public JadwalView() {
        labelHariIni.setMaxWidth(Double.MAX_VALUE);
        listJadwal.setStyle(GayaTampilan.DAFTAR);
        VBox kartuForm = new VBox(GayaTampilan.JARAK_BAGIAN, buatForm(), buatTombol());
        kartuForm.setStyle(GayaTampilan.KARTU);

        Label judulDaftar = new Label("Daftar Jadwal Kuliah (urut hari dan jam)");
        judulDaftar.setStyle(GayaTampilan.JUDUL_BAGIAN);

        root = new VBox(GayaTampilan.JARAK_BAGIAN, labelHariIni, kartuForm, judulDaftar, listJadwal);
        root.setStyle(GayaTampilan.LATAR_HALAMAN);
        root.setPadding(new Insets(GayaTampilan.PADDING_HALAMAN));
        VBox.setVgrow(listJadwal, Priority.ALWAYS);
    }

    private GridPane buatForm() {
        cbHari.getItems().addAll(Hari.values());
        cbHari.setValue(Hari.SENIN);
        tfMataKuliah.setPromptText("contoh: Pemrograman Berorientasi Objek");
        tfJamMulai.setPromptText("HH:mm, contoh: 08:00");
        tfJamSelesai.setPromptText("HH:mm, contoh: 10:30");
        tfRuangan.setPromptText("contoh: Lab 1");
        tfDosen.setPromptText("nama dosen");

        GridPane form = BarisForm.buatForm();
        BarisForm.tambah(form, 0, "Mata kuliah", tfMataKuliah);
        BarisForm.tambah(form, 1, "Hari", cbHari);
        BarisForm.tambah(form, 2, "Jam mulai", tfJamMulai);
        BarisForm.tambah(form, 3, "Jam selesai", tfJamSelesai);
        BarisForm.tambah(form, 4, "Ruangan", tfRuangan);
        BarisForm.tambah(form, 5, "Dosen", tfDosen);
        return form;
    }

    private HBox buatTombol() {
        btnSimpan.setStyle(GayaTampilan.tombol(GayaTampilan.WARNA_BIRU));
        btnBatal.setStyle(GayaTampilan.tombol(GayaTampilan.WARNA_ABU));
        btnEdit.setStyle(GayaTampilan.tombol(GayaTampilan.WARNA_ORANYE));
        btnHapus.setStyle(GayaTampilan.tombol(GayaTampilan.WARNA_MERAH));
        tampilkanModeEdit(false);
        return new HBox(GayaTampilan.JARAK_TOMBOL, btnSimpan, btnBatal, btnEdit, btnHapus);
    }

    /**
     * Mengambil layout utama halaman untuk dipasang ke jendela.
     *
     * @return layout halaman Jadwal Kuliah
     */
    public VBox getRoot() {
        return root;
    }

    /**
     * Mengambil teks mata kuliah yang diketik pengguna.
     *
     * @return teks mata kuliah
     */
    public String getMataKuliah() {
        return tfMataKuliah.getText().trim();
    }

    /**
     * Mengambil hari yang dipilih pengguna.
     *
     * @return hari terpilih
     */
    public Hari getHari() {
        return cbHari.getValue();
    }

    /**
     * Mengambil teks jam mulai yang diketik pengguna.
     *
     * @return teks jam mulai
     */
    public String getTeksJamMulai() {
        return tfJamMulai.getText().trim();
    }

    /**
     * Mengambil teks jam selesai yang diketik pengguna.
     *
     * @return teks jam selesai
     */
    public String getTeksJamSelesai() {
        return tfJamSelesai.getText().trim();
    }

    /**
     * Mengambil teks ruangan yang diketik pengguna.
     *
     * @return teks ruangan
     */
    public String getRuangan() {
        return tfRuangan.getText().trim();
    }

    /**
     * Mengambil teks nama dosen yang diketik pengguna.
     *
     * @return teks nama dosen
     */
    public String getDosen() {
        return tfDosen.getText().trim();
    }

    /**
     * Mengambil jadwal yang sedang dipilih pada daftar.
     *
     * @return jadwal terpilih, atau null jika belum ada yang dipilih
     */
    public JadwalKuliah getJadwalDipilih() {
        return listJadwal.getSelectionModel().getSelectedItem();
    }

    /**
     * Mengambil tombol Tambah/Simpan agar Controller dapat memasang aksinya.
     * Teksnya berubah menjadi "Simpan Perubahan" saat mode edit.
     *
     * @return tombol Tambah Jadwal atau Simpan Perubahan
     */
    public Button getBtnSimpan() {
        return btnSimpan;
    }

    /**
     * Mengambil tombol Batal Edit agar Controller dapat memasang aksinya.
     *
     * @return tombol Batal Edit
     */
    public Button getBtnBatal() {
        return btnBatal;
    }

    /**
     * Mengambil tombol Edit agar Controller dapat memasang aksinya.
     *
     * @return tombol Edit Jadwal
     */
    public Button getBtnEdit() {
        return btnEdit;
    }

    /**
     * Mengambil tombol Hapus agar Controller dapat memasang aksinya.
     *
     * @return tombol Hapus Jadwal
     */
    public Button getBtnHapus() {
        return btnHapus;
    }

    /**
     * Mengosongkan kolom isian teks.
     */
    public void kosongkanForm() {
        tfMataKuliah.clear();
        tfJamMulai.clear();
        tfJamSelesai.clear();
        tfRuangan.clear();
        tfDosen.clear();
    }

    /**
     * Mengisi kolom isian dengan data sebuah jadwal agar dapat diedit.
     *
     * @param jadwal jadwal yang akan diedit
     */
    public void isiForm(JadwalKuliah jadwal) {
        tfMataKuliah.setText(jadwal.getMataKuliah());
        cbHari.setValue(jadwal.getWaktu().getHari());
        tfJamMulai.setText(jadwal.getWaktu().getJamMulai().toString());
        tfJamSelesai.setText(jadwal.getWaktu().getJamSelesai().toString());
        tfRuangan.setText(jadwal.getRuangan());
        tfDosen.setText(jadwal.getDosen());
    }

    /**
     * Mengubah tampilan tombol sesuai mode: tambah atau edit.
     *
     * @param modeEdit true jika sedang mengedit jadwal
     */
    public void tampilkanModeEdit(boolean modeEdit) {
        btnSimpan.setText(modeEdit ? TEKS_TOMBOL_SIMPAN : TEKS_TOMBOL_TAMBAH);
        btnBatal.setVisible(modeEdit);
        btnBatal.setManaged(modeEdit);
    }

    /**
     * Menampilkan daftar jadwal pada layar.
     *
     * @param daftar jadwal yang ditampilkan
     */
    public void tampilkanDaftar(List<JadwalKuliah> daftar) {
        listJadwal.getItems().setAll(daftar);
    }

    /**
     * Menampilkan banner jadwal kuliah hari ini.
     *
     * @param hariIni hari ini
     * @param jadwalHariIni jadwal yang berlangsung hari ini
     */
    public void tampilkanJadwalHariIni(Hari hariIni, List<JadwalKuliah> jadwalHariIni) {
        if (jadwalHariIni.isEmpty()) {
            labelHariIni.setText("Tidak ada kuliah hari ini (" + hariIni + ").");
        } else {
            String ringkasan = jadwalHariIni.stream()
                    .map(jadwal -> jadwal.getMataKuliah() + " " + jadwal.getWaktu().getJamMulai())
                    .collect(Collectors.joining(", "));
            labelHariIni.setText("Kuliah hari ini (" + hariIni + "): " + ringkasan);
        }
        labelHariIni.setStyle(GayaTampilan.banner(
                GayaTampilan.LATAR_BANNER_INFO, GayaTampilan.TEKS_BANNER_INFO));
    }
}
