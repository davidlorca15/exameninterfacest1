package com.cesur.taller.controller;

import com.cesur.taller.Main;
import com.cesur.taller.model.Taller;
import com.cesur.taller.model.TipoVehiculo;
import com.cesur.taller.model.Vehiculo;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.Locale;
import java.util.Map;

public class MainController {

    private Main app;
    private Taller taller;
    private FilteredList<Vehiculo> vehiculosFiltrados;

    @FXML
    private TextField txtBuscarMatricula;

    @FXML
    private ComboBox<String> cmbFiltroTipo;

    @FXML
    private TableView<Vehiculo> tablaVehiculos;

    @FXML
    private TableColumn<Vehiculo, String> colMatricula;

    @FXML
    private TableColumn<Vehiculo, String> colTipo;

    @FXML
    private TableColumn<Vehiculo, String> colPropietario;

    @FXML
    private TableColumn<Vehiculo, String> colTelefono;

    @FXML
    private TableColumn<Vehiculo, String> colEstado;

    @FXML
    private Label lblResumenTipos;

    @FXML
    private Label lblTotalFacturado;

    @FXML
    public void initialize() {
        colMatricula.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getMatricula()));
        colTipo.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getTipo().getEtiqueta()));
        colPropietario.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getPropietario()));
        colTelefono.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getTelefono()));
        colEstado.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getEstado()));

        cmbFiltroTipo.getItems().add("Todos los tipos");
        for (TipoVehiculo tipo : TipoVehiculo.values()) {
            cmbFiltroTipo.getItems().add(tipo.getEtiqueta());
        }
        cmbFiltroTipo.setValue("Todos los tipos");

        txtBuscarMatricula.textProperty().addListener((obs, oldVal, newVal) -> aplicarFiltro());
        cmbFiltroTipo.valueProperty().addListener((obs, oldVal, newVal) -> aplicarFiltro());
    }

    public void setContexto(Main app, Taller taller) {
        this.app = app;
        this.taller = taller;
        this.vehiculosFiltrados = new FilteredList<>(taller.getVehiculos(), v -> true);
        tablaVehiculos.setItems(vehiculosFiltrados);
        actualizarResumen();
        aplicarFiltro();
    }

    private void aplicarFiltro() {
        if (vehiculosFiltrados == null) {
            return;
        }
        String texto = txtBuscarMatricula.getText() == null ? "" : txtBuscarMatricula.getText().trim().toLowerCase(Locale.ROOT);
        String tipoSeleccionado = cmbFiltroTipo.getValue();
        vehiculosFiltrados.setPredicate(vehiculo -> {
            boolean coincideMatricula = texto.isEmpty()
                    || vehiculo.getMatricula().toLowerCase(Locale.ROOT).contains(texto);
            boolean coincideTipo = tipoSeleccionado == null
                    || "Todos los tipos".equals(tipoSeleccionado)
                    || vehiculo.getTipo().getEtiqueta().equals(tipoSeleccionado);
            return coincideMatricula && coincideTipo;
        });
    }

    @FXML
    private void onNuevoVehiculo() {
        app.mostrarAltaVehiculo();
    }

    @FXML
    private void onVerFicha() {
        Vehiculo seleccionado = tablaVehiculos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selecciona un vehículo",
                    "Debes seleccionar un vehículo de la lista para ver su ficha.");
            return;
        }
        app.mostrarFichaVehiculo(seleccionado);
    }

    @FXML
    private void onEliminarVehiculo() {
        Vehiculo seleccionado = tablaVehiculos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selecciona un vehículo",
                    "Debes seleccionar un vehículo de la lista para eliminarlo.");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar baja");
        confirmacion.setHeaderText("Eliminar vehículo " + seleccionado.getMatricula());
        confirmacion.setContentText("¿Seguro que deseas eliminar el vehículo de " + seleccionado.getPropietario() + "?");

        confirmacion.showAndWait().ifPresent(respuesta -> {
            if (respuesta == ButtonType.OK) {
                taller.eliminarVehiculo(seleccionado);
                actualizarResumen();
                tablaVehiculos.refresh();
            }
        });
    }

    public void actualizarResumen() {
        if (taller == null) {
            return;
        }
        Map<TipoVehiculo, Integer> conteo = taller.contarPorTipo();
        StringBuilder sb = new StringBuilder();
        for (TipoVehiculo tipo : TipoVehiculo.values()) {
            if (sb.length() > 0) {
                sb.append(" · ");
            }
            sb.append(tipo.getEtiqueta()).append(": ").append(conteo.getOrDefault(tipo, 0));
        }
        lblResumenTipos.setText(sb.toString());
        lblTotalFacturado.setText(String.format(Locale.forLanguageTag("es-ES"),
                "Total facturado: %.2f €", taller.getTotalFacturado()));
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
