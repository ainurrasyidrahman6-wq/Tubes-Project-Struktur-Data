package application;

import javafx.collections.*;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.sql.*;

public class PengurusCRUD {

    private static TableView<Pengurus> table = new TableView<>();
    private static ObservableList<Pengurus> pengurusList = FXCollections.observableArrayList();
    private static ObservableList<anggota> anggotaList = FXCollections.observableArrayList();

    public static void show() {
        Stage stage = new Stage();
        VBox root = new VBox(10);
        root.setPadding(new Insets(10));

        // ===== TABLE =====
        TableColumn<Pengurus, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(data ->
                data.getValue().idpengurusProperty().asObject());

        TableColumn<Pengurus, Integer> colAnggota = new TableColumn<>("ID Anggota");
        colAnggota.setCellValueFactory(data ->
                data.getValue().anggotaIdProperty().asObject());

        TableColumn<Pengurus, String> colPeriode = new TableColumn<>("Periode");
        colPeriode.setCellValueFactory(data ->
                data.getValue().periodeProperty());

        TableColumn<Pengurus, String> colJabatan = new TableColumn<>("Jabatan");
        colJabatan.setCellValueFactory(data ->
                data.getValue().jabatanProperty());

        table.getColumns().addAll(colId, colAnggota, colPeriode, colJabatan);
        table.setItems(pengurusList);

        // ===== BUTTON =====
        Button addBtn = new Button("Tambah");
        Button editBtn = new Button("Edit");
        Button deleteBtn = new Button("Hapus");

        HBox btnBox = new HBox(10, addBtn, editBtn, deleteBtn);

        addBtn.setOnAction(e -> showAddForm());
        editBtn.setOnAction(e -> showEditForm());
        deleteBtn.setOnAction(e -> deleteData());

        root.getChildren().addAll(table, btnBox);

        stage.setScene(new Scene(root, 700, 400));
        stage.setTitle("CRUD Pengurus");
        stage.show();

        loadAnggota();
        loadData();
    }

    // ===== LOAD DATA =====
    private static void loadData() {
        pengurusList.clear();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps =
                     conn.prepareStatement("SELECT * FROM pengurus")) {

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                pengurusList.add(new Pengurus(
                        rs.getInt("id_pengurus"),
                        rs.getInt("id_anggota"),
                        rs.getString("periode"),
                        rs.getString("jabatan")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void loadAnggota() {
        anggotaList.clear();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps =
                     conn.prepareStatement("SELECT * FROM anggota")) {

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

    // ===== ADD =====
    private static void showAddForm() {
        Stage stage = new Stage();
        GridPane grid = createGrid();

        ComboBox<anggota> anggotaBox = new ComboBox<>(anggotaList);
        TextField periodeField = new TextField();
        TextField jabatanField = new TextField();

        grid.add(new Label("Anggota:"), 0, 0);
        grid.add(anggotaBox, 1, 0);
        grid.add(new Label("Periode:"), 0, 1);
        grid.add(periodeField, 1, 1);
        grid.add(new Label("Jabatan:"), 0, 2);
        grid.add(jabatanField, 1, 2);

        Button save = new Button("Simpan");
        save.setOnAction(e -> {
            anggota a = anggotaBox.getValue();
            if (a == null) {
                showAlert("Peringatan", "Silakan pilih anggota");
                return;
            }

            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement ps =
                         conn.prepareStatement(
                                 "INSERT INTO pengurus (id_anggota, periode, jabatan) VALUES (?, ?, ?)")) {

                ps.setInt(1, a.getIdAnggota());
                ps.setString(2, periodeField.getText());
                ps.setString(3, jabatanField.getText());
                ps.executeUpdate();

                loadData();
                stage.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        });

        stage.setScene(new Scene(new VBox(10, grid, save), 400, 250));
        stage.show();
    }

    // ===== EDIT =====
    private static void showEditForm() {
        Pengurus p = table.getSelectionModel().getSelectedItem();
        if (p == null) {
            showAlert("Peringatan", "Pilih data pengurus terlebih dahulu");
            return;
        }

        Stage stage = new Stage();
        GridPane grid = createGrid();

        TextField periodeField = new TextField(p.getPeriode());
        TextField jabatanField = new TextField(p.getJabatan());

        grid.add(new Label("Periode:"), 0, 0);
        grid.add(periodeField, 1, 0);
        grid.add(new Label("Jabatan:"), 0, 1);
        grid.add(jabatanField, 1, 1);

        Button save = new Button("Update");
        save.setOnAction(e -> {
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement ps =
                         conn.prepareStatement(
                                 "UPDATE pengurus SET periode=?, jabatan=? WHERE id_pengurus=?")) {

                ps.setString(1, periodeField.getText());
                ps.setString(2, jabatanField.getText());
                ps.setInt(3, p.getIdPengurus());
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

    // ===== DELETE =====
    private static void deleteData() {
        Pengurus p = table.getSelectionModel().getSelectedItem();
        if (p == null) {
            showAlert("Peringatan", "Pilih data pengurus terlebih dahulu");
            return;
        }

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps =
                     conn.prepareStatement(
                             "DELETE FROM pengurus WHERE id_pengurus=?")) {

            ps.setInt(1, p.getIdPengurus());
            ps.executeUpdate();
            loadData();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static GridPane createGrid() {
        GridPane g = new GridPane();
        g.setHgap(10);
        g.setVgap(10);
        g.setPadding(new Insets(10));
        return g;
    }

    // ===== ALERT =====
    private static void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
