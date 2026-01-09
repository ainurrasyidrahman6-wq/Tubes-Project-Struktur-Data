package application;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class KehadiranCRUD {

    private static TableView<Kehadiran> table = new TableView<>();
    private static ObservableList<Kehadiran> kehadiranList = FXCollections.observableArrayList();
    private static ObservableList<anggota> anggotaList = FXCollections.observableArrayList();
    private static ObservableList<Kegiatan> kegiatanList = FXCollections.observableArrayList();

    public static void show() {
        Stage stage = new Stage();
        VBox root = new VBox(10);
        root.setPadding(new Insets(10));

        table = new TableView<>();

        TableColumn<Kehadiran, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(d -> d.getValue().idkehadiranProperty().asObject());

        TableColumn<Kehadiran, Integer> colAnggota = new TableColumn<>("ID Anggota");
        colAnggota.setCellValueFactory(d -> d.getValue().anggotaIdProperty().asObject());

        TableColumn<Kehadiran, Integer> colKegiatan = new TableColumn<>("ID Kegiatan");
        colKegiatan.setCellValueFactory(d -> d.getValue().kegiatanIdProperty().asObject());

        TableColumn<Kehadiran, String> colStatus = new TableColumn<>("Status Hadir");
        colStatus.setCellValueFactory(d -> d.getValue().statusHadirProperty());

        TableColumn<Kehadiran, String> colKeterangan = new TableColumn<>("Keterangan");
        colKeterangan.setCellValueFactory(d -> d.getValue().keteranganProperty());

        table.getColumns().addAll(colId, colAnggota, colKegiatan, colStatus, colKeterangan);
        table.setItems(kehadiranList);

        Button addBtn = new Button("Tambah");
        Button editBtn = new Button("Edit");
        Button delBtn = new Button("Hapus");

        HBox btnBox = new HBox(10, addBtn, editBtn, delBtn);

        addBtn.setOnAction(e -> showAddForm());
        editBtn.setOnAction(e -> showEditForm());
        delBtn.setOnAction(e -> deleteData());

        root.getChildren().addAll(table, btnBox);

        stage.setScene(new Scene(root, 800, 400));
        stage.setTitle("CRUD Kehadiran");
        stage.show();

        loadAnggota();
        loadKegiatan();
        loadData();
    }

    // ================= LOAD DATA =================
    private static void loadData() {
        kehadiranList.clear();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM kehadiran")) {

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                kehadiranList.add(new Kehadiran(
                        rs.getInt("id_kehadiran"),
                        rs.getInt("id_anggota"),
                        rs.getInt("id_kegiatan"),
                        rs.getString("status_hadir"),
                        rs.getString("keterangan")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void loadAnggota() {
        anggotaList.clear();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM anggota")) {

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                anggotaList.add(new anggota(
                        rs.getInt("id_anggota"),
                        rs.getString("nama"),
                        rs.getString("nba"),
                        rs.getString("cabang"),
                        rs.getString("jabatan"),
                        rs.getString("nomor_hp")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void loadKegiatan() {
        kegiatanList.clear();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM kegiatan")) {

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                kegiatanList.add(new Kegiatan(
                        rs.getInt("id_kegiatan"),
                        rs.getString("nama_kegiatan"),
                        rs.getDate("tanggal"),
                        rs.getString("tempat"),
                        rs.getString("jenis_kegiatan")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ================= ADD =================
    private static void showAddForm() {
        Stage stage = new Stage();
        stage.setTitle("Tambah Kehadiran");

        GridPane grid = createFormLayout();

        ComboBox<anggota> anggotaCB = new ComboBox<>(anggotaList);
        ComboBox<Kegiatan> kegiatanCB = new ComboBox<>(kegiatanList);
        TextField statusField = new TextField();
        TextField ketField = new TextField();

        grid.add(new Label("Anggota:"), 0, 0);
        grid.add(anggotaCB, 1, 0);
        grid.add(new Label("Kegiatan:"), 0, 1);
        grid.add(kegiatanCB, 1, 1);
        grid.add(new Label("Status Hadir:"), 0, 2);
        grid.add(statusField, 1, 2);
        grid.add(new Label("Keterangan:"), 0, 3);
        grid.add(ketField, 1, 3);

        Button save = new Button("Simpan");
        save.setOnAction(e -> {
            anggota a = anggotaCB.getValue();
            Kegiatan k = kegiatanCB.getValue();

            if (a != null && k != null) {
                try (Connection conn = DBConnection.getConnection();
                     PreparedStatement ps = conn.prepareStatement(
                             "INSERT INTO kehadiran (id_anggota, id_kegiatan, status_hadir, keterangan) VALUES (?,?,?,?)"
                     )) {

                    ps.setInt(1, a.getIdAnggota());
                    ps.setInt(2, k.getIdkegiatan());
                    ps.setString(3, statusField.getText());
                    ps.setString(4, ketField.getText());
                    ps.executeUpdate();

                    loadData();
                    stage.close();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        });

        stage.setScene(new Scene(new VBox(10, grid, save), 400, 300));
        stage.show();
    }

    // ================= EDIT =================
    private static void showEditForm() {
        Kehadiran sel = table.getSelectionModel().getSelectedItem();
        if (sel == null) {
            showAlert("Pilih Data", "Pilih data kehadiran.");
            return;
        }

        Stage stage = new Stage();
        stage.setTitle("Edit Kehadiran");

        GridPane grid = createFormLayout();

        TextField statusField = new TextField(sel.getStatusHadir());
        TextField ketField = new TextField(sel.getKeterangan());

        grid.add(new Label("Status Hadir:"), 0, 0);
        grid.add(statusField, 1, 0);
        grid.add(new Label("Keterangan:"), 0, 1);
        grid.add(ketField, 1, 1);

        Button save = new Button("Simpan");
        save.setOnAction(e -> {
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement ps = conn.prepareStatement(
                         "UPDATE kehadiran SET status_hadir=?, keterangan=? WHERE id_kehadiran=?"
                 )) {

                ps.setString(1, statusField.getText());
                ps.setString(2, ketField.getText());
                ps.setInt(3, sel.getIdKehadiran());
                ps.executeUpdate();

                loadData();
                stage.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        });

        stage.setScene(new Scene(new VBox(10, grid, save), 350, 200));
        stage.show();
    }

    // ================= DELETE =================
    private static void deleteData() {
        Kehadiran sel = table.getSelectionModel().getSelectedItem();
        if (sel == null) {
            showAlert("Pilih Data", "Pilih data kehadiran.");
            return;
        }

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "DELETE FROM kehadiran WHERE id_kehadiran=?"
             )) {

            ps.setInt(1, sel.getIdKehadiran());
            ps.executeUpdate();
            loadData();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ================= HELPER =================
    private static GridPane createFormLayout() {
        GridPane g = new GridPane();
        g.setHgap(10);
        g.setVgap(10);
        return g;
    }

    private static void showAlert(String t, String m) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle(t);
        a.setContentText(m);
        a.showAndWait();
    }
}
