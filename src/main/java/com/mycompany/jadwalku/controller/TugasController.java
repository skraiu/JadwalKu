package com.mycompany.jadwalku.controller;

import com.mycompany.jadwalku.model.PengelolaTugas;
import com.mycompany.jadwalku.model.Tugas;
import com.mycompany.jadwalku.view.PesanDialog;
import com.mycompany.jadwalku.view.TugasView;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.function.Consumer;

/**
 * Penghubung antara {@link TugasView} dan {@link PengelolaTugas}.
 * Menerima aksi tombol, meneruskannya ke Model, lalu memperbarui tampilan.
 */
public class TugasController {
    private static final DateTimeFormatter FORMAT_TANGGAL =
            DateTimeFormatter.ofPattern("dd-MM-uuuu").withResolverStyle(ResolverStyle.STRICT);

    private final PengelolaTugas model;
    private final TugasView view;

    /**
     * Menghubungkan View dengan Model dan menampilkan data awal.
     *
     * @param model pengelola tugas
     * @param view tampilan halaman Tugas
     */
    public TugasController(PengelolaTugas model, TugasView view) {
        this.model = model;
        this.view = view;
        pasangAksi();
        perbaruiTampilan();
    }

    private void pasangAksi() {
        view.getBtnTambah().setOnAction(e -> tambahTugas());
        view.getBtnSelesai().setOnAction(e -> jalankanPadaPilihan(tugas -> model.tandaiSelesai(tugas.getId())));
        view.getBtnHapus().setOnAction(e -> jalankanPadaPilihan(tugas -> model.hapus(tugas.getId())));
    }

    private void tambahTugas() {
        try {
            model.tambahTugas(view.getMataKuliah(), view.getNamaTugas(), bacaTenggat());
            view.kosongkanForm();
            perbaruiTampilan();
            PesanDialog.tampilkanInfo("Berhasil", "Tugas berhasil ditambahkan.");
        } catch (DateTimeParseException e) {
            PesanDialog.tampilkanKesalahan("Format tanggal salah",
                    "Gunakan format dd-MM-yyyy, contoh: 20-12-2026.");
        } catch (IllegalArgumentException e) {
            PesanDialog.tampilkanPeringatan("Data belum lengkap", e.getMessage());
        }
    }

    private LocalDate bacaTenggat() {
        String teks = view.getTeksTenggat();
        return teks.isBlank() ? null : LocalDate.parse(teks, FORMAT_TANGGAL);
    }

    private void jalankanPadaPilihan(Consumer<Tugas> aksi) {
        Tugas dipilih = view.getTugasDipilih();
        if (dipilih == null) {
            PesanDialog.tampilkanBelumDipilih("tugas");
            return;
        }
        aksi.accept(dipilih);
        perbaruiTampilan();
    }

    private void perbaruiTampilan() {
        LocalDate hariIni = LocalDate.now();
        view.tampilkanDaftar(model.getDaftarUrutTenggat(), hariIni);
        view.tampilkanPengingat(model.hitungMendesak(hariIni));
    }
}
