package view;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class AppLauncher extends Application {

    private double xOffset = 0;
    private double yOffset = 0;

    @Override
    public void start(Stage stage) {
        try {
            // Carga la ruta del FXML
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/resources/SceneBuilder/Login.fxml"));
            Scene scene = new Scene(fxmlLoader.load());

            // Carga el CSS
            String css = getClass().getResource("/resources/estilos.css").toExternalForm();
            scene.getStylesheets().add(css);

            // Oculta Menu bar de Java
            stage.initStyle(StageStyle.TRANSPARENT);
            scene.setFill(Color.TRANSPARENT);

            //Mover ventana Login
            scene.setOnMousePressed(event -> {
                xOffset = event.getSceneX();
                yOffset = event.getSceneY();
            });

            scene.setOnMouseDragged(event -> {
                stage.setX(event.getScreenX() - xOffset);
                stage.setY(event.getScreenY() - yOffset);
            });

            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            System.err.println("Error al cargar el Login FX: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}