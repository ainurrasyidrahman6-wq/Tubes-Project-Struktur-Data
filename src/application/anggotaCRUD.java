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

public class anggotaCRUD {

    private static TableView<anggota> table = new TableView<>();
    private static ObservableList<anggota> anggotaList = FXCollections.observableArrayList();

    public static void show() {
        Stage stage = new Stage();
        VBox root = new VBox(10);
        root.setPadding(new Insets(10));

        // ================= TABLE =================
        TableColumn<anggota, Integer> colid_anggota = new TableColumn<>("ID");
        colid_anggota.setCellValueFactory(data -> data.getValue().idAnggotaProperty().asObject());

        TableColumn<anggota, String> colnama = new TableColumn<>("Nama");
        colnama.setCellValueFactory(data -> data.getValue().namaProperty());

        TableColumn<anggota, String> colnba = new TableColumn<>("NBA");
        colnba.setCellValueFactory(data -> data.getValue().nbaProperty());

        TableColumn<anggota, String> colcabang = new TableColumn<>("Cabang");
        colcabang.setCellValueFactory(data -> data.getValue().cabangProperty());

        TableColumn<anggota, String> coljabatan = new TableColumn<>("Jabatan");
        coljabatan.setCellValueFactory(data -> data.getValue().jabatanProperty());

        TableColumn<anggota, String> colnomerHP = new TableColumn<>("Nomor HP");
        colnomerHP.setCellValueFactory(data -> data.getValue().nomorHpProperty());

        table.getColumns().addAll(
        		colid_anggota, colnama, colnba, colcabang, coljabatan, colnomerHP
        );
        table.setItems(anggotaList);

        // ================= BUTTON =================
        Button addBtn = new Button("Tambah");
        Button editBtn = new Button("Edit");
        Button deleteBtn = new Button("Hapus");

        addBtn.setOnAction(e -> showAddForm());
        editBtn.setOnAction(e -> showEditForm());
        deleteBtn.setOnAction(e -> deleteData());

        HBox btnBox = new HBox(10, addBtn, editBtn, deleteBtn);

        root.getChildren().addAll(table, btnBox);

        stage.setScene(new Scene(root, 800, 400));
        stage.setTitle("CRUD Anggota");
        stage.show();

        loadData();
    }

    // ================= LOAD DATA =================
    private static void loadData() {
        anggotaList.clear();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "SELECT * FROM anggota ORDER BY id_anggota"
             )) {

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

    // ================= ADD =================
    private static void showAddForm() {
        Stage formStage = new Stage();
        formStage.setTitle("Tambah Anggota");

        GridPane grid = createFormLayout();

        TextField namaField = new TextField();
        TextField nbaField = new TextField();
        TextField cabangField = new TextField();
        TextField jabatanField = new TextField();
        TextField noHpField = new TextField();

        grid.add(new Label("Nama"), 0, 0);
        grid.add(namaField, 1, 0);
        grid.add(new Label("NBA"), 0, 1);
        grid.add(nbaField, 1, 1);
        grid.add(new Label("Cabang"), 0, 2);
        grid.add(cabangField, 1, 2);
        grid.add(new Label("Jabatan"), 0, 3);
        grid.add(jabatanField, 1, 3);
        grid.add(new Label("Nomor HP"), 0, 4);
        grid.add(noHpField, 1, 4);

        Button saveBtn = new Button("Simpan");
        saveBtn.setOnAction(e -> {
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement ps = conn.prepareStatement(
                         "INSERT INTO anggota (nama, nba, cabang, jabatan, nomor_hp) VALUES (?, ?, ?, ?, ?)"
                 )) {
                ps.setString(1, namaField.getText());
                ps.setString(2, nbaField.getText());
                ps.setString(3, cabangField.getText());
                ps.setString(4, jabatanField.getText());
                ps.setString(5, noHpField.getText());
                ps.executeUpdate();

                loadData();
                formStage.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        });

        VBox root = new VBox(10, grid, saveBtn);
        root.setPadding(new Insets(10));
        formStage.setScene(new Scene(root, 350, 280));
        formStage.show();
    }

    // ================= EDIT =================
    private static void showEditForm() {
        anggota selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Pilih Data", "Pilih anggota yang akan diedit");
            return;
        }

        Stage formStage = new Stage();
        formStage.setTitle("Edit Anggota");

        GridPane grid = createFormLayout();

        TextField namaField = new TextField(selected.getNama());
        TextField nbaField = new TextField(selected.getNba());
        TextField cabangField = new TextField(selected.getCabang());
        TextField jabatanField = new TextField(selected.getJabatan());
        TextField noHpField = new TextField(selected.getNomorHp());

        grid.add(new Label("Nama"), 0, 0);
        grid.add(namaField, 1, 0);
        grid.add(new Label("NBA"), 0, 1);
        grid.add(nbaField, 1, 1);
        grid.add(new Label("Cabang"), 0, 2);
        grid.add(cabangField, 1, 2);
        grid.add(new Label("Jabatan"), 0, 3);
        grid.add(jabatanField, 1, 3);
        grid.add(new Label("Nomor HP"), 0, 4);
        grid.add(noHpField, 1, 4);

        Button saveBtn = new Button("Simpan");
        saveBtn.setOnAction(e -> {
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement ps = conn.prepareStatement(
                         "UPDATE anggota SET nama=?, nba=?, cabang=?, jabatan=?, nomor_hp=? WHERE id_anggota=?"
                 )) {
                ps.setString(1, namaField.getText());
                ps.setString(2, nbaField.getText());
                ps.setString(3, cabangField.getText());
                ps.setString(4, jabatanField.getText());
                ps.setString(5, noHpField.getText());
                ps.setInt(6, selected.getIdAnggota());
                ps.executeUpdate();

                loadData();
                formStage.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        });

        VBox root = new VBox(10, grid, saveBtn);
        root.setPadding(new Insets(10));
        formStage.setScene(new Scene(root, 350, 280));
        formStage.show();
    }

    // ================= DELETE =================
    private static void deleteData() {
        anggota selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Pilih Data", "Pilih anggota yang akan dihapus");
            return;
        }

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "DELETE FROM anggota WHERE id_anggota=?"
             )) {
            ps.setInt(1, selected.getIdAnggota());
            ps.executeUpdate();
            loadData();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ================= HELPER =================
    private static GridPane createFormLayout() {
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        return grid;
    }

    private static void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
