package application;

import javafx.beans.property.*;

public class Kehadiran {

    private IntegerProperty idKehadiran;
    private IntegerProperty anggotaId;
    private IntegerProperty kegiatanId;
    private StringProperty statusHadir;
    private StringProperty keterangan;
    private StringProperty namaAnggota;
    private StringProperty namaKegiatan;

    public Kehadiran(int idKehadiran, int anggotaId, int kegiatanId,
                     String statusHadir, String keterangan) {

        this.idKehadiran = new SimpleIntegerProperty(idKehadiran);
        this.anggotaId = new SimpleIntegerProperty(anggotaId);
        this.kegiatanId = new SimpleIntegerProperty(kegiatanId);
        this.statusHadir = new SimpleStringProperty(statusHadir);
        this.keterangan = new SimpleStringProperty(keterangan);
    }

    public Kehadiran(int idKehadiran, int anggotaId, int kegiatanId,
                     String statusHadir, String keterangan,
                     String namaAnggota, String namaKegiatan) {

        this.idKehadiran = new SimpleIntegerProperty(idKehadiran);
        this.anggotaId = new SimpleIntegerProperty(anggotaId);
        this.kegiatanId = new SimpleIntegerProperty(kegiatanId);
        this.statusHadir = new SimpleStringProperty(statusHadir);
        this.keterangan = new SimpleStringProperty(keterangan);
        this.namaAnggota = new SimpleStringProperty(namaAnggota);
        this.namaKegiatan = new SimpleStringProperty(namaKegiatan);
    }

    public int getIdKehadiran() {
        return idKehadiran.get();
    }

    public IntegerProperty idkehadiranProperty() {
        return idKehadiran;
    }

    public int getAnggotaId() {
        return anggotaId.get();
    }

    public IntegerProperty anggotaIdProperty() {
        return anggotaId;
    }

    public int getKegiatanId() {
        return kegiatanId.get();
    }

    public IntegerProperty kegiatanIdProperty() {
        return kegiatanId;
    }

    public String getStatusHadir() {
        return statusHadir.get();
    }

    public StringProperty statusHadirProperty() {
        return statusHadir;
    }

    public String getKeterangan() {
        return keterangan.get();
    }

    public StringProperty keteranganProperty() {
        return keterangan;
    }

    public StringProperty namaAnggotaProperty() {
        return namaAnggota;
    }

    public StringProperty namaKegiatanProperty() {
        return namaKegiatan;
    }
}
