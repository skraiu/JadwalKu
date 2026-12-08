package com.mycompany.jadwalku.model;

import java.io.Serializable;

/**
 * @author sekarayumaheswari
 */
public class DataAplikasi implements Serializable {
    private static final long serialVersionUID = 1L;

    private final PengelolaTugas pengelolaTugas;
    private final PengelolaJadwal pengelolaJadwal;

    
    public DataAplikasi(PengelolaTugas pengelolaTugas, PengelolaJadwal pengelolaJadwal) {
        this.pengelolaTugas = pengelolaTugas;
        this.pengelolaJadwal = pengelolaJadwal;
    }

    
    public PengelolaTugas getPengelolaTugas() {
        return pengelolaTugas;
    }

    
    public PengelolaJadwal getPengelolaJadwal() {
        return pengelolaJadwal;
    }
}
