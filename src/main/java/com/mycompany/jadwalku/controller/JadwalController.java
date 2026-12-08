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
 * Menerima aksi tombol, meneruskannya ke Model, memperbarui tampilan,
 * dan memicu penyimpanan data setiap kali ada perubahan.
 */
public class JadwalController {
    private static final String JUDUL_DATA_TIDAK_VALID = "Data tidak valid";

    private final PengelolaJadwal model;
    private final JadwalView view;
    private final Runnable simpanData;
    private JadwalKuliah jadwalDiedit;

    /**
     * Menghubungkan View dengan Model dan menampilkan data awal.
     *
     * @param model pengelola jadwal
     * @param view tampilan halaman Jadwal Kuliah
     * @param simpanData aksi yang dijalankan setelah data berubah untuk menyimpan ke berkas
     */
    public JadwalController(PengelolaJadwal model, JadwalView view, Runnable simpanData) {
        this.model = model;
        this.view = view;
        this.simpanData = simpanData;
        pasangAksi();
        perbaruiTampilan();
    }

    private void pasangAksi() {
        view.getBtnSimpan().setOnAction(e -> simpanForm());
        view.getBtnBatal().setOnAction(e -> batalEdit());
        view.getBtnEdit().setOnAction(e -> mulaiEdit());
        view.getBtnHapus().setOnAction(e -> hapusJadwal());
    }

    private void simpanForm() {
        try {
            WaktuKuliah waktu = new WaktuKuliah(view.getHari(),
                    bacaJam(view.getTeksJamMulai()), bacaJam(view.getTeksJamSelesai()));
            if (jadwalDiedit == null) {
                tambahJadwal(waktu);
            } else {
                ubahJadwal(waktu);
            }
        } catch (DateTimeParseException e) {
            PesanDialog.tampilkanKesalahan("Format jam salah",
                    "Gunakan format HH:mm, contoh: 08:00.");
        } catch (IllegalArgumentException e) {
            PesanDialog.tampilkanPeringatan(JUDUL_DATA_TIDAK_VALID, e.getMessage());
        }
    }

    private void tambahJadwal(WaktuKuliah waktu) {
        model.tambahJadwal(view.getMataKuliah(), waktu, view.getRuangan(), view.getDosen());
        selesaiMengisiForm("Jadwal berhasil ditambahkan.");
    }

    private void ubahJadwal(WaktuKuliah waktu) {
        boolean ditemukan = model.ubahJadwal(jadwalDiedit.getId(),
                view.getMataKuliah(), waktu, view.getRuangan(), view.getDosen());
        if (ditemukan) {
            selesaiMengisiForm("Jadwal berhasil diubah.");
        } else {
            PesanDialog.tampilkanPeringatan("Tidak ditemukan", "Jadwal yang diedit sudah tidak ada.");
            batalEdit();
            perbaruiSetelahPerubahan();
        }
    }

    private void selesaiMengisiForm(String pesanBerhasil) {
        batalEdit();
        perbaruiSetelahPerubahan();
        PesanDialog.tampilkanInfo("Berhasil", pesanBerhasil);
    }

    private LocalTime bacaJam(String teks) {
        return teks.isBlank() ? null : LocalTime.parse(teks);
    }

    private void mulaiEdit() {
        JadwalKuliah dipilih = view.getJadwalDipilih();
        if (dipilih == null) {
            PesanDialog.tampilkanBelumDipilih("jadwal");
            return;
        }
        jadwalDiedit = dipilih;
        view.isiForm(dipilih);
        view.tampilkanModeEdit(true);
    }

    private void batalEdit() {
        jadwalDiedit = null;
        view.kosongkanForm();
        view.tampilkanModeEdit(false);
    }

    private void hapusJadwal() {
        JadwalKuliah dipilih = view.getJadwalDipilih();
        if (dipilih == null) {
            PesanDialog.tampilkanBelumDipilih("jadwal");
            return;
        }
        model.hapus(dipilih.getId());
        if (dipilih == jadwalDiedit) {
            batalEdit();
        }
        perbaruiSetelahPerubahan();
    }

    private void perbaruiSetelahPerubahan() {
        perbaruiTampilan();
        simpanData.run();
    }

    private void perbaruiTampilan() {
        Hari hariIni = Hari.dari(LocalDate.now().getDayOfWeek());
        view.tampilkanDaftar(model.getDaftarUrut());
        view.tampilkanJadwalHariIni(hariIni, model.jadwalPada(hariIni));
    }
}
