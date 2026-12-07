package com.mycompany.jadwalku.view;

import com.mycompany.jadwalku.model.StatusTenggat;
import com.mycompany.jadwalku.model.Tugas;
import java.time.LocalDate;
import java.util.List;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

/**
 * Tampilan halaman Tugas. Hanya mengatur komponen dan teks di layar;
 * semua aturan dan perhitungan ada di Model.
 */
public class TugasView {
    private final TextField tfMataKuliah = new TextField();
    private final TextField tfNamaTugas = new TextField();
    private final TextField tfTenggat = new TextField();
    private final Button btnTambah = new Button("Tambah Tugas");
    private final Button btnSelesai = new Button("Tandai Selesai");
    private final Button btnHapus = new Button("Hapus Tugas");
    private final Label labelPengingat = new Label();
    private final ListView<Tugas> listTugas = new ListView<>();
    private final VBox root;
    private LocalDate tanggalTampil = LocalDate.now();

    /**
     * Menyusun seluruh komponen halaman Tugas.
     */
    public TugasView() {
        labelPengingat.setMaxWidth(Double.MAX_VALUE);
        siapkanDaftar();
        VBox kartuForm = new VBox(GayaTampilan.JARAK_BAGIAN, buatForm(), buatTombol());
        kartuForm.setStyle(GayaTampilan.KARTU);

        Label judulDaftar = new Label("Daftar Tugas (tenggat terdekat di atas)");
        judulDaftar.setStyle(GayaTampilan.JUDUL_BAGIAN);

        root = new VBox(GayaTampilan.JARAK_BAGIAN, labelPengingat, kartuForm, judulDaftar, listTugas);
        root.setStyle(GayaTampilan.LATAR_HALAMAN);
        root.setPadding(new Insets(GayaTampilan.PADDING_HALAMAN));
        VBox.setVgrow(listTugas, Priority.ALWAYS);
    }

    private GridPane buatForm() {
        tfMataKuliah.setPromptText("contoh: Basis Data");
        tfNamaTugas.setPromptText("contoh: Laporan Proyek Akhir");
        tfTenggat.setPromptText("dd-MM-yyyy, contoh: 20-12-2026");

        GridPane form = BarisForm.buatForm();
        BarisForm.tambah(form, 0, "Mata kuliah", tfMataKuliah);
        BarisForm.tambah(form, 1, "Nama tugas", tfNamaTugas);
        BarisForm.tambah(form, 2, "Tenggat", tfTenggat);
        return form;
    }

    private HBox buatTombol() {
        btnTambah.setStyle(GayaTampilan.tombol(GayaTampilan.WARNA_BIRU));
        btnSelesai.setStyle(GayaTampilan.tombol(GayaTampilan.WARNA_HIJAU));
        btnHapus.setStyle(GayaTampilan.tombol(GayaTampilan.WARNA_MERAH));
        return new HBox(GayaTampilan.JARAK_TOMBOL, btnTambah, btnSelesai, btnHapus);
    }

    private void siapkanDaftar() {
        listTugas.setStyle(GayaTampilan.DAFTAR);
        listTugas.setCellFactory(daftar -> new ListCell<Tugas>() {
            @Override
            protected void updateItem(Tugas tugas, boolean kosong) {
                super.updateItem(tugas, kosong);
                if (kosong || tugas == null) {
                    setText(null);
                    setStyle("");
                    return;
                }
                setText(tugas.tampilkanInfo(tanggalTampil));
                setStyle(gayaStatus(tugas.getStatus(tanggalTampil)));
            }
        });
    }

    private String gayaStatus(StatusTenggat status) {
        switch (status) {
            case SELESAI:
                return GayaTampilan.sel(GayaTampilan.WARNA_TEKS_SELESAI, false);
            case TERLEWAT:
                return GayaTampilan.sel(GayaTampilan.WARNA_TEKS_TERLEWAT, true);
            case HARI_INI:
            case BESOK:
                return GayaTampilan.sel(GayaTampilan.WARNA_TEKS_MENDESAK, true);
            default:
                return GayaTampilan.sel(GayaTampilan.WARNA_TEKS_BIASA, false);
        }
    }

    /**
     * Mengambil layout utama halaman untuk dipasang ke jendela.
     *
     * @return layout halaman Tugas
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
     * Mengambil teks nama tugas yang diketik pengguna.
     *
     * @return teks nama tugas
     */
    public String getNamaTugas() {
        return tfNamaTugas.getText().trim();
    }

    /**
     * Mengambil teks tenggat yang diketik pengguna.
     *
     * @return teks tenggat
     */
    public String getTeksTenggat() {
        return tfTenggat.getText().trim();
    }

    /**
     * Mengambil tugas yang sedang dipilih pada daftar.
     *
     * @return tugas terpilih, atau null jika belum ada yang dipilih
     */
    public Tugas getTugasDipilih() {
        return listTugas.getSelectionModel().getSelectedItem();
    }

    /**
     * Mengambil tombol Tambah agar Controller dapat memasang aksinya.
     *
     * @return tombol Tambah Tugas
     */
    public Button getBtnTambah() {
        return btnTambah;
    }

    /**
     * Mengambil tombol Tandai Selesai agar Controller dapat memasang aksinya.
     *
     * @return tombol Tandai Selesai
     */
    public Button getBtnSelesai() {
        return btnSelesai;
    }

    /**
     * Mengambil tombol Hapus agar Controller dapat memasang aksinya.
     *
     * @return tombol Hapus Tugas
     */
    public Button getBtnHapus() {
        return btnHapus;
    }

    /**
     * Mengosongkan seluruh kolom isian.
     */
    public void kosongkanForm() {
        tfMataKuliah.clear();
        tfNamaTugas.clear();
        tfTenggat.clear();
    }

    /**
     * Menampilkan daftar tugas pada layar.
     *
     * @param daftar tugas yang ditampilkan
     * @param hariIni tanggal acuan untuk keterangan tenggat dan warna
     */
    public void tampilkanDaftar(List<Tugas> daftar, LocalDate hariIni) {
        tanggalTampil = hariIni;
        listTugas.getItems().setAll(daftar);
    }

    /**
     * Menampilkan banner pengingat tenggat.
     *
     * @param jumlahMendesak jumlah tugas yang terlewat, jatuh tempo hari ini, atau besok
     */
    public void tampilkanPengingat(long jumlahMendesak) {
        if (jumlahMendesak > 0) {
            labelPengingat.setText("Pengingat: " + jumlahMendesak + " tugas terlewat, hari ini, atau besok!");
            labelPengingat.setStyle(GayaTampilan.banner(
                    GayaTampilan.LATAR_BANNER_BAHAYA, GayaTampilan.TEKS_BANNER_BAHAYA));
        } else {
            labelPengingat.setText("Pengingat: tidak ada tugas yang mendesak.");
            labelPengingat.setStyle(GayaTampilan.banner(
                    GayaTampilan.LATAR_BANNER_AMAN, GayaTampilan.TEKS_BANNER_AMAN));
        }
    }
}
