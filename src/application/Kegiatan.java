package application;

import javafx.beans.property.*;

public class Kegiatan {

    private IntegerProperty id;
    private StringProperty namaKegiatan;
    private ObjectProperty<java.sql.Date> tanggal;
    private StringProperty tempat;
    private StringProperty jenisKegiatan;


    public Kegiatan(int id, String nama, java.sql.Date tanggal,
                    String tempat, String jenis) {

        this.id = new SimpleIntegerProperty(id);
        this.namaKegiatan = new SimpleStringProperty(nama);
        this.tanggal = new SimpleObjectProperty<>(tanggal);
        this.tempat = new SimpleStringProperty(tempat);
        this.jenisKegiatan = new SimpleStringProperty(jenis);
    }

    public int getIdkegiatan() {
        return id.get();
    }

    public IntegerProperty idProperty() {
        return id;
    }
    
    public String getNamaKegiatan() {
        return namaKegiatan.get();
    }

    public StringProperty namaKegiatanProperty() {
        return namaKegiatan;
    }

    public java.sql.Date getTanggal() {
        return tanggal.get();
    }

    public ObjectProperty<java.sql.Date> tanggalProperty() {
        return tanggal;
    }

    public String getTempat() {
        return tempat.get();
    }

    public StringProperty tempatProperty() {
        return tempat;
    }

    public String getJenisKegiatan() {
        return jenisKegiatan.get();
    }

    public StringProperty jenisKegiatanProperty() {
        return jenisKegiatan;
    }


@Override
public String toString() {
    return getNamaKegiatan(); // yang tampil di ComboBox
	}
}
