package com.mycompany.jadwalku.model;

/**
 * @author sekarayumaheswari
 */
public class JadwalKuliah extends Kegiatan {
    private static final long serialVersionUID = 1L;

    private final WaktuKuliah waktu;
    private final String ruangan;
    private final String dosen;

    
    public JadwalKuliah(int id, String mataKuliah, WaktuKuliah waktu, String ruangan, String dosen) {
        super(id, mataKuliah);
        if (waktu == null) {
            throw new IllegalArgumentException("Waktu kuliah tidak boleh kosong.");
        }
        this.waktu = waktu;
        this.ruangan = validasiTeks(ruangan, "Ruangan");
        this.dosen = validasiNama(dosen, "Dosen");
    }

    
    public WaktuKuliah getWaktu() {
        return waktu;
    }

   
    public String getRuangan() {
        return ruangan;
    }

    
    public String getDosen() {
        return dosen;
    }

    
    public boolean berlangsungPada(Hari hari) {
        return waktu.getHari() == hari;
    }

    
    @Override
    public String tampilkanInfo() {
        return "[" + getId() + "] " + getMataKuliah()
                + " | " + waktu.tampilkanInfo()
                + " | Ruang " + ruangan
                + " | " + dosen;
    }
}
