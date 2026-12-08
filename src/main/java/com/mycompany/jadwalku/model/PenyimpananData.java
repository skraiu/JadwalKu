package com.mycompany.jadwalku.model;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;

/**
 * 
 * @author sekarayumaheswari
 */
public class PenyimpananData {
    private static final String NAMA_FOLDER = "JadwalKu";
    private static final String NAMA_BERKAS = "data.dat";
    private static final String PESAN_TIDAK_DIKENALI = "Isi berkas data tidak dikenali.";

    private final Path berkas;

    
    public PenyimpananData(Path berkas) {
        this.berkas = berkas;
    }

    
    public static Path lokasiBawaan() {
        return Path.of(System.getProperty("user.home"), NAMA_FOLDER, NAMA_BERKAS);
    }

    
    public void simpan(DataAplikasi data) throws IOException {
        Files.createDirectories(berkas.toAbsolutePath().getParent());
        try (ObjectOutputStream keluar = new ObjectOutputStream(Files.newOutputStream(berkas))) {
            keluar.writeObject(data);
        }
    }

    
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
