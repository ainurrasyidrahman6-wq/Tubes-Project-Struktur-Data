package application;

import javafx.beans.property.*;

public class Pengurus {

    private IntegerProperty idPengurus;
    private IntegerProperty anggotaId;
    private StringProperty periode;
    private StringProperty jabatan;
    private StringProperty namaAnggota;

    public Pengurus(int idPengurus, int anggotaId, String periode, String jabatan) {
        this.idPengurus = new SimpleIntegerProperty(idPengurus);
        this.anggotaId = new SimpleIntegerProperty(anggotaId);
        this.periode = new SimpleStringProperty(periode);
        this.jabatan = new SimpleStringProperty(jabatan);
    }

    public Pengurus(int idPengurus, int anggotaId, String periode,
                    String jabatan, String namaAnggota) {
        this.idPengurus = new SimpleIntegerProperty(idPengurus);
        this.anggotaId = new SimpleIntegerProperty(anggotaId);
        this.periode = new SimpleStringProperty(periode);
        this.jabatan = new SimpleStringProperty(jabatan);
        this.namaAnggota = new SimpleStringProperty(namaAnggota);
    }

    public int getIdPengurus() {
        return idPengurus.get();
    }

    public IntegerProperty idpengurusProperty() {
        return idPengurus;
    }

    public int getAnggotaId() {
        return anggotaId.get();
    }

    public IntegerProperty anggotaIdProperty() {
        return anggotaId;
    }

    public String getPeriode() {
        return periode.get();
    }

    public StringProperty periodeProperty() {
        return periode;
    }

    public String getJabatan() {
        return jabatan.get();
    }

    public StringProperty jabatanProperty() {
        return jabatan;
    }

    public StringProperty namaAnggotaProperty() {
        return namaAnggota;
    }
}
