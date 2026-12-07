package com.mycompany.jadwalku.controller;

import com.mycompany.jadwalku.model.Hari;
import com.mycompany.jadwalku.model.JadwalKuliah;
import com.mycompany.jadwalku.model.PengelolaJadwal;
import com.mycompany.jadwalku.model.WaktuKuliah;
import com.mycompany.jadwalku.view.JadwalView;
import com.mycompany.jadwalku.view.PesanDialog;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;

/**
 * Penghubung antara {@link JadwalView} dan {@link PengelolaJadwal}.
 * Menerima aksi tombol, meneruskannya ke Model, lalu memperbarui tampilan.
 */
public class JadwalController {
    private final PengelolaJadwal model;
    private final JadwalView view;

    /**
     * Menghubungkan View dengan Model dan menampilkan data awal.
     *
     * @param model pengelola jadwal
     * @param view tampilan halaman Jadwal Kuliah
     */
    public JadwalController(PengelolaJadwal model, JadwalView view) {
        this.model = model;
        this.view = view;
        pasangAksi();
        perbaruiTampilan();
    }

    private void pasangAksi() {
        view.getBtnTambah().setOnAction(e -> tambahJadwal());
        view.getBtnHapus().setOnAction(e -> hapusJadwal());
    }

    private void tambahJadwal() {
        try {
            WaktuKuliah waktu = new WaktuKuliah(view.getHari(),
                    bacaJam(view.getTeksJamMulai()), bacaJam(view.getTeksJamSelesai()));
            model.tambahJadwal(view.getMataKuliah(), waktu, view.getRuangan(), view.getDosen());
            view.kosongkanForm();
            perbaruiTampilan();
            PesanDialog.tampilkanInfo("Berhasil", "Jadwal berhasil ditambahkan.");
        } catch (DateTimeParseException e) {
            PesanDialog.tampilkanKesalahan("Format jam salah",
                    "Gunakan format HH:mm, contoh: 08:00.");
        } catch (IllegalArgumentException e) {
            PesanDialog.tampilkanPeringatan("Data belum lengkap", e.getMessage());
        }
    }

    private LocalTime bacaJam(String teks) {
        return teks.isBlank() ? null : LocalTime.parse(teks);
    }

    private void hapusJadwal() {
        JadwalKuliah dipilih = view.getJadwalDipilih();
        if (dipilih == null) {
            PesanDialog.tampilkanBelumDipilih("jadwal");
            return;
        }
        model.hapus(dipilih.getId());
        perbaruiTampilan();
    }

    private void perbaruiTampilan() {
        Hari hariIni = Hari.dari(LocalDate.now().getDayOfWeek());
        view.tampilkanDaftar(model.getDaftarUrut());
        view.tampilkanJadwalHariIni(hariIni, model.jadwalPada(hariIni));
    }
}
