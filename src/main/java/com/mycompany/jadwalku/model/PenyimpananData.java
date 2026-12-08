package com.mycompany.jadwalku.model;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;

/**
 * Menyimpan dan memuat data aplikasi ke berkas memakai object serialization,
 * sehingga data tidak hilang ketika aplikasi ditutup.
 */
public class PenyimpananData {
    private static final String NAMA_FOLDER = "JadwalKu";
    private static final String NAMA_BERKAS = "data.dat";
    private static final String PESAN_TIDAK_DIKENALI = "Isi berkas data tidak dikenali.";

    private final Path berkas;

    /**
     * Membuat penyimpanan untuk berkas tertentu.
     *
     * @param berkas lokasi berkas data
     */
    public PenyimpananData(Path berkas) {
        this.berkas = berkas;
    }

    /**
     * Menentukan lokasi berkas bawaan, yaitu folder JadwalKu di folder rumah pengguna.
     *
     * @return lokasi berkas data bawaan
     */
    public static Path lokasiBawaan() {
        return Path.of(System.getProperty("user.home"), NAMA_FOLDER, NAMA_BERKAS);
    }

    /**
     * Menyimpan seluruh data ke berkas. Folder tujuan dibuat jika belum ada.
     *
     * @param data data yang disimpan
     * @throws IOException jika berkas tidak dapat ditulis
     */
    public void simpan(DataAplikasi data) throws IOException {
        Files.createDirectories(berkas.toAbsolutePath().getParent());
        try (ObjectOutputStream keluar = new ObjectOutputStream(Files.newOutputStream(berkas))) {
            keluar.writeObject(data);
        }
    }

    /**
     * Memuat data dari berkas.
     *
     * @return data yang tersimpan, atau kosong jika berkas belum ada
     * @throws IOException jika berkas ada tetapi rusak atau tidak dikenali
     */
    public Optional<DataAplikasi> muat() throws IOException {
        if (!Files.exists(berkas)) {
            return Optional.empty();
        }
        try (ObjectInputStream masuk = new ObjectInputStream(Files.newInputStream(berkas))) {
            Object isi = masuk.readObject();
            if (isi instanceof DataAplikasi) {
                return Optional.of((DataAplikasi) isi);
            }
            throw new IOException(PESAN_TIDAK_DIKENALI);
        } catch (ClassNotFoundException e) {
            throw new IOException(PESAN_TIDAK_DIKENALI, e);
        }
    }
}
