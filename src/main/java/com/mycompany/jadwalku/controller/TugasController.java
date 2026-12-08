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
 * Menerima aksi tombol, meneruskannya ke Model, memperbarui tampilan,
 * dan memicu penyimpanan data setiap kali ada perubahan.
 */
public class TugasController {
    private static final DateTimeFormatter FORMAT_TANGGAL =
            DateTimeFormatter.ofPattern("dd-MM-uuuu").withResolverStyle(ResolverStyle.STRICT);
    private static final String JUDUL_DATA_TIDAK_VALID = "Data tidak valid";

    private final PengelolaTugas model;
    private final TugasView view;
    private final Runnable simpanData;
    private Tugas tugasDiedit;

    /**
     * Menghubungkan View dengan Model dan menampilkan data awal.
     *
     * @param model pengelola tugas
     * @param view tampilan halaman Tugas
     * @param simpanData aksi yang dijalankan setelah data berubah untuk menyimpan ke berkas
     */
    public TugasController(PengelolaTugas model, TugasView view, Runnable simpanData) {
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
        view.getBtnSelesai().setOnAction(e -> jalankanPadaPilihan(tugas -> model.tandaiSelesai(tugas.getId())));
        view.getBtnHapus().setOnAction(e -> jalankanPadaPilihan(this::hapusTugas));
    }

    private void simpanForm() {
        try {
            LocalDate tenggat = bacaTenggat();
            if (tugasDiedit == null) {
                tambahTugas(tenggat);
            } else {
                ubahTugas(tenggat);
            }
        } catch (DateTimeParseException e) {
            PesanDialog.tampilkanKesalahan("Format tanggal salah",
                    "Gunakan format dd-MM-yyyy, contoh: 20-12-2026.");
        } catch (IllegalArgumentException e) {
            PesanDialog.tampilkanPeringatan(JUDUL_DATA_TIDAK_VALID, e.getMessage());
        }
    }

    private void tambahTugas(LocalDate tenggat) {
        model.tambahTugas(view.getMataKuliah(), view.getNamaTugas(), tenggat);
        selesaiMengisiForm("Tugas berhasil ditambahkan.");
    }

    private void ubahTugas(LocalDate tenggat) {
        boolean ditemukan = model.ubahTugas(tugasDiedit.getId(),
                view.getMataKuliah(), view.getNamaTugas(), tenggat);
        if (ditemukan) {
            selesaiMengisiForm("Tugas berhasil diubah.");
        } else {
            PesanDialog.tampilkanPeringatan("Tidak ditemukan", "Tugas yang diedit sudah tidak ada.");
            batalEdit();
            perbaruiSetelahPerubahan();
        }
    }

    private void selesaiMengisiForm(String pesanBerhasil) {
        batalEdit();
        perbaruiSetelahPerubahan();
        PesanDialog.tampilkanInfo("Berhasil", pesanBerhasil);
    }

    private void mulaiEdit() {
        Tugas dipilih = view.getTugasDipilih();
        if (dipilih == null) {
            PesanDialog.tampilkanBelumDipilih("tugas");
            return;
        }
        tugasDiedit = dipilih;
        view.isiForm(dipilih);
        view.tampilkanModeEdit(true);
    }

    private void batalEdit() {
        tugasDiedit = null;
        view.kosongkanForm();
        view.tampilkanModeEdit(false);
    }

    private void hapusTugas(Tugas tugas) {
        model.hapus(tugas.getId());
        if (tugas == tugasDiedit) {
            batalEdit();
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
        perbaruiSetelahPerubahan();
    }

    private void perbaruiSetelahPerubahan() {
        perbaruiTampilan();
        simpanData.run();
    }

    private void perbaruiTampilan() {
        LocalDate hariIni = LocalDate.now();
        view.tampilkanDaftar(model.getDaftarUrutTenggat(), hariIni);
        view.tampilkanPengingat(model.hitungMendesak(hariIni));
    }
}
