package application;

import javafx.beans.property.*;

public class anggota {

    private IntegerProperty idAnggota;
    private StringProperty nba;
    private StringProperty nama;
    private StringProperty cabang;
    private StringProperty jabatan;
    private StringProperty nomorHp;

    public anggota(int idAnggota, String nba, String nama,
                   String cabang, String jabatan, String nomorHp) {

        this.idAnggota = new SimpleIntegerProperty(idAnggota);
        this.nba = new SimpleStringProperty(nba);
        this.nama = new SimpleStringProperty(nama);
        this.cabang = new SimpleStringProperty(cabang);
        this.jabatan = new SimpleStringProperty(jabatan);
        this.nomorHp = new SimpleStringProperty(nomorHp);
    }

    public int getIdAnggota() 
    { return idAnggota.get(); 
    
    }
    
    public IntegerProperty idAnggotaProperty() 
    { return idAnggota; 
    }

    public String getNba() 
    { return nba.get(); 
    }
    
    public StringProperty nbaProperty() 
    { return nba; 
    }

    public String getNama() 
    { return nama.get(); 
    }
    
    public StringProperty namaProperty() 
    { return nama; 
    }

    public String getCabang() 
    { return cabang.get(); 
    }
    
    public StringProperty cabangProperty() 
    { return cabang; 
    }

    public String getJabatan() 
    { return jabatan.get(); 
    }
    
    public StringProperty jabatanProperty() 
    { return jabatan; 
    }

    public String getNomorHp() 
    { return nomorHp.get(); 
    }
    
    public StringProperty nomorHpProperty() 
    { return nomorHp; 
    }
    
    @Override
    public String toString() {
        return getNama(); // yang tampil di ComboBox
    }
}
