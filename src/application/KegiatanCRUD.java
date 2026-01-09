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
import java.time.LocalDate;
import java.sql.Date;

public class KegiatanCRUD {

    private static TableView<Kegiatan> table = new TableView<>();
    private static ObservableList<Kegiatan> kegiatanList = FXCollections.observableArrayList();

    public static void show() {
        Stage stage = new Stage();
        VBox root = new VBox();
        root.setPadding(new Insets(10));
        root.setSpacing(10);

        table = new TableView<>();

        TableColumn<Kegiatan, Integer> colIdkegiatan = new TableColumn<>("ID");
        colIdkegiatan.setCellValueFactory(data -> data.getValue().idProperty().asObject());

        TableColumn<Kegiatan, String> colnamaKegiatan = new TableColumn<>("Nama Kegiatan");
        colnamaKegiatan.setCellValueFactory(data -> data.getValue().namaKegiatanProperty());

        TableColumn<Kegiatan, java.sql.Date> coltanggal = new TableColumn<>("Tanggal");
        coltanggal.setCellValueFactory(data -> data.getValue().tanggalProperty());

        TableColumn<Kegiatan, String> colTempat = new TableColumn<>("Tempat");
        colTempat.setCellValueFactory(data -> data.getValue().tempatProperty());

        TableColumn<Kegiatan, String> colJenis = new TableColumn<>("Jenis Kegiatan");
        colJenis.setCellValueFactory(data -> data.getValue().jenisKegiatanProperty());

        table.getColumns().addAll(colIdkegiatan, colnamaKegiatan, coltanggal, colTempat, colJenis);
        table.setItems(kegiatanList);

        // Tombol CRUD
        Button addButton = new Button("Tambah");
        Button editButton = new Button("Edit");
        Button deleteButton = new Button("Hapus");

        HBox buttonBox = new HBox(10, addButton, editButton, deleteButton);

        addButton.setOnAction(e -> showAddForm());
        editButton.setOnAction(e -> showEditForm());
        deleteButton.setOnAction(e -> deleteData());

        root.getChildren().addAll(table, buttonBox);

        Scene scene = new Scene(root, 800, 400);
        stage.setScene(scene);
        stage.setTitle("CRUD Kegiatan");
        stage.show();

        loadData();
    }

    // ================= LOAD DATA =================
    private static void loadData() {
        kegiatanList.clear();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT * FROM kegiatan")) {

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Kegiatan kegiatan = new Kegiatan(
                        rs.getInt("id_kegiatan"),
                        rs.getString("nama_kegiatan"),
                        rs.getDate("tanggal"),
                        rs.getString("tempat"),
                        rs.getString("jenis_kegiatan")
                );
                kegiatanList.add(kegiatan);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ================= ADD =================
    private static void showAddForm() {
        Stage formStage = new Stage();
        formStage.setTitle("Tambah Kegiatan");

        GridPane grid = createFormLayout();

        TextField namaField = new TextField();
        DatePicker tanggalPicker = new DatePicker();
        TextField tempatField = new TextField();
        TextField jenisField = new TextField();

        grid.add(new Label("Nama Kegiatan:"), 0, 0);
        grid.add(namaField, 1, 0);
        grid.add(new Label("Tanggal:"), 0, 1);
        grid.add(tanggalPicker, 1, 1);
        grid.add(new Label("Tempat:"), 0, 2);
        grid.add(tempatField, 1, 2);
        grid.add(new Label("Jenis Kegiatan:"), 0, 3);
        grid.add(jenisField, 1, 3);

        Button saveButton = new Button("Simpan");
        saveButton.setOnAction(e -> {
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(
                         "INSERT INTO kegiatan (nama_kegiatan, tanggal, tempat, jenis_kegiatan) VALUES (?, ?, ?, ?)"
                 )) {

                stmt.setString(1, namaField.getText());
                stmt.setDate(2, Date.valueOf(tanggalPicker.getValue()));
                stmt.setString(3, tempatField.getText());
                stmt.setString(4, jenisField.getText());
                stmt.executeUpdate();

                loadData();
                formStage.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        });

        VBox formRoot = new VBox(10, grid, saveButton);
        formRoot.setPadding(new Insets(10));

        Scene scene = new Scene(formRoot, 350, 260);
        formStage.setScene(scene);
        formStage.show();
    }

    // ================= EDIT =================
    private static void showEditForm() {
        Kegiatan selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Pilih Kegiatan", "Silakan pilih kegiatan yang akan diedit.");
            return;
        }

        Stage formStage = new Stage();
        formStage.setTitle("Edit Kegiatan");

        GridPane grid = createFormLayout();

        TextField namaField = new TextField(selected.getNamaKegiatan());
        DatePicker tanggalPicker = new DatePicker(selected.getTanggal().toLocalDate());
        TextField tempatField = new TextField(selected.getTempat());
        TextField jenisField = new TextField(selected.getJenisKegiatan());

        grid.add(new Label("Nama Kegiatan:"), 0, 0);
        grid.add(namaField, 1, 0);
        grid.add(new Label("Tanggal:"), 0, 1);
        grid.add(tanggalPicker, 1, 1);
        grid.add(new Label("Tempat:"), 0, 2);
        grid.add(tempatField, 1, 2);
        grid.add(new Label("Jenis Kegiatan:"), 0, 3);
        grid.add(jenisField, 1, 3);

        Button saveButton = new Button("Simpan");
        saveButton.setOnAction(e -> {
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(
                         "UPDATE kegiatan SET nama_kegiatan=?, tanggal=?, tempat=?, jenis_kegiatan=? WHERE id_kegiatan=?"
                 )) {

                stmt.setString(1, namaField.getText());
                stmt.setDate(2, Date.valueOf(tanggalPicker.getValue()));
                stmt.setString(3, tempatField.getText());
                stmt.setString(4, jenisField.getText());
                stmt.setInt(5, selected.getIdkegiatan());
                stmt.executeUpdate();

                loadData();
                formStage.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        });

        VBox formRoot = new VBox(10, grid, saveButton);
        formRoot.setPadding(new Insets(10));

        Scene scene = new Scene(formRoot, 350, 260);
        formStage.setScene(scene);
        formStage.show();
    }

    // ================= DELETE =================
    private static void deleteData() {
        Kegiatan selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Pilih Kegiatan", "Silakan pilih kegiatan yang akan dihapus.");
            return;
        }

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(
                     "DELETE FROM kegiatan WHERE id_kegiatan=?"
             )) {
            stmt.setInt(1, selected.getIdkegiatan());
            stmt.executeUpdate();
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

    private static void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
