package org.example;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

public class controlador implements Initializable {

    @FXML
    private ComboBox<String> combobox;

    // Referencia a la ventana secundaria (solo se creará una)
    private Stage ventanagestor;

    // Caché para los paneles cargados
    private Map<String, Parent> cachePaneles = new HashMap<>();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Agregar items al ComboBox
        combobox.getItems().addAll("BorderPane", "GridPane", "StackPane", "FlowPane",
                "HBox", "VBox", "TilePane", "AnchorPane");

        // Listener para cuando se seleccione un item
        combobox.setOnAction(event -> {
            String seleccion = combobox.getSelectionModel().getSelectedItem();
            if (seleccion != null) {
                mostrarsegundaventana(seleccion);
            }
        });
    }

    private void mostrarsegundaventana(String seleccion) {
        try {
            // Cargar el panel correspondiente
            Parent panel = obtenerPanel(seleccion);

            // Si la ventana secundaria no existe, crearla
            if (ventanagestor == null) {
                ventanagestor = new Stage();
                ventanagestor.setTitle("acomodo en: " + seleccion);

                Scene scene = new Scene(panel);
                ventanagestor.setScene(scene);

                // Configurar para que cuando se cierre la ventana secundaria,
                // podamos crear una nueva después si es necesario
                ventanagestor.setOnCloseRequest(e -> {
                    ventanagestor = null;
                });

                ventanagestor.show();
            } else {
                // Si ya existe, solo actualizar el contenido
                ventanagestor.getScene().setRoot(panel);

                // Si la ventana estaba minimizada o detrás, traerla al frente
                ventanagestor.toFront();
            }

        } catch (IOException e) {
            e.printStackTrace();

        }
    }

    private Parent obtenerPanel(String seleccion) throws IOException {
        // Verificar si ya tenemos el panel en caché
        Parent panel = cachePaneles.get(seleccion);

        if (panel == null) {
            // Si no está en caché, cargarlo
            String fxmlPath = obtenerRutaFXML(seleccion);
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            panel = loader.load();

            // Guardar en caché
            cachePaneles.put(seleccion, panel);

        } else {
        }

        return panel;
    }

    private String obtenerRutaFXML(String seleccion) {
        switch (seleccion) {
            case "BorderPane": return "/borderpane.fxml";
            case "GridPane": return "/gridpane.fxml";
            case "StackPane": return "/stackpane.fxml";
            case "FlowPane": return "/flowpane.fxml";
            case "VBox": return "/vbox.fxml";
            case "HBox": return "/hbox.fxml";
            case "TilePane": return "/Tilepane.fxml";
            case "AnchorPane": return "/anchorpane.fxml";
            default: return "/default.fxml";

        }
    }
}

