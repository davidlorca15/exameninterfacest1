import com.cesur.taller.controller.AltaVehiculoController;
import com.cesur.taller.controller.FichaVehiculoController;
import com.cesur.taller.controller.MainController;
import com.cesur.taller.data.TallerDatos;
import com.cesur.taller.model.Taller;
import com.cesur.taller.model.Vehiculo;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class Main extends Application {

    private static final double ANCHO_MOVIL = 412;
    private static final double ALTO_MOVIL = 820;

    private Stage stage;
    private Taller taller;
    private MainController mainController;
    private Parent mainRoot;

    @Override
    public void start(Stage primaryStage) throws IOException {
        this.stage = primaryStage;
        this.taller = TallerDatos.crearTallerInicial();

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/cesur/taller_autoplus/main-view.fxml"));
        this.mainRoot = loader.load();
        this.mainController = loader.getController();
        this.mainController.setContexto(this, taller);

        Scene scene = new Scene(mainRoot, ANCHO_MOVIL, ALTO_MOVIL);
        URL cssUrl = getClass().getResource("/com/cesur/taller_autoplus/styles.css");
        if (cssUrl != null) {
            scene.getStylesheets().add(cssUrl.toExternalForm());
        }

        stage.setTitle("Taller AutoPlus");
        stage.setMinWidth(360);
        stage.setMinHeight(640);
        stage.setScene(scene);
        stage.show();
    }

    public void mostrarVentanaPrincipal() {
        if (mainController != null) {
            mainController.actualizarResumen();
        }
        stage.getScene().setRoot(mainRoot);
    }

    public void mostrarAltaVehiculo() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/cesur/taller_autoplus/alta-vehiculo-view.fxml"));
            Parent root = loader.load();
            AltaVehiculoController controller = loader.getController();
            controller.setContexto(this, taller);
            stage.getScene().setRoot(root);
        } catch (IOException e) {
            throw new RuntimeException("Error al cargar alta-vehiculo-view.fxml", e);
        }
    }

    public void mostrarFichaVehiculo(Vehiculo vehiculo) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/cesur/taller_autoplus/ficha-vehiculo-view.fxml"));
            Parent root = loader.load();
            FichaVehiculoController controller = loader.getController();
            controller.setContexto(this, vehiculo);
            stage.getScene().setRoot(root);
        } catch (IOException e) {
            throw new RuntimeException("Error al cargar ficha-vehiculo-view.fxml", e);
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}