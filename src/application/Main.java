package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {

        MenuBar menuBar = new MenuBar();

        Menu menuData = new Menu("Data");

        MenuItem anggotaMenu   = new MenuItem("Anggota");
        MenuItem kegiatanMenu  = new MenuItem("Kegiatan");
        MenuItem pengurusMenu  = new MenuItem("Pengurus");
        MenuItem kehadiranMenu = new MenuItem("Kehadiran");

        menuData.getItems().addAll(
                anggotaMenu,
                kegiatanMenu,
                pengurusMenu,
                kehadiranMenu
        );

        Menu menuLaporan = new Menu("Laporan");
        MenuItem laporanAnggota   = new MenuItem("Laporan Anggota");
        MenuItem laporanKegiatan  = new MenuItem("Laporan Kegiatan");

        menuLaporan.getItems().addAll(
                laporanAnggota,
                laporanKegiatan
        );

        menuBar.getMenus().addAll(menuData, menuLaporan);

        VBox root = new VBox(menuBar);

        Image image = new Image(getClass().getResourceAsStream("Img/IPM.jpeg"));
        BackgroundImage backgroundImage = new BackgroundImage(
                image,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                new BackgroundSize(
                        BackgroundSize.AUTO,
                        BackgroundSize.AUTO,
                        false,
                        false,
                        true,
                        false
                )
        );
        root.setBackground(new Background(backgroundImage));

        Scene scene = new Scene(root, 800, 600);

        
        anggotaMenu.setOnAction(e -> anggotaCRUD.show());
        kegiatanMenu.setOnAction(e -> KegiatanCRUD.show());
        pengurusMenu.setOnAction(e -> PengurusCRUD.show());
        kehadiranMenu.setOnAction(e -> KehadiranCRUD.show());

        // laporanAnggota.setOnAction(e -> LaporanAnggota.show());
        // laporanKegiatan.setOnAction(e -> LaporanKegiatan.show());

        primaryStage.setTitle("Sistem Informasi Organisasi");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}