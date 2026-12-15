package com.cesur.taller.controller;

import com.cesur.taller.Main;
import com.cesur.taller.model.Vehiculo;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class FichaVehiculoController {

    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private Main app;
    private Vehiculo vehiculo;

    @FXML
    private Label lblDatosVehiculo;

    @FXML
    private Label lblTotalesVehiculo;

    @FXML
    private TableView<Vehiculo.Reparacion> tablaReparaciones;

    @FXML
    private TableColumn<Vehiculo.Reparacion, String> colFechaRep;

    @FXML
    private TableColumn<Vehiculo.Reparacion, String> colMotivoRep;

    @FXML
    private TableColumn<Vehiculo.Reparacion, String> colImporteRep;

    @FXML
    private DatePicker dpFechaRep;

    @FXML
    private TextField txtMotivoRep;

    @FXML
    private TextField txtImporteRep;

    @FXML
    private Label lblErrorRep;

    @FXML
    public void initialize() {
        colFechaRep.setCellValueFactory(data -> new SimpleStringProperty(
                data.getValue().getFecha() != null ? data.getValue().getFecha().format(FORMATO_FECHA) : ""));
        colMotivoRep.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getMotivo()));
        colImporteRep.setCellValueFactory(data -> new SimpleStringProperty(
                String.format(Locale.forLanguageTag("es-ES"), "%.2f €", data.getValue().getImporte())));

        dpFechaRep.setValue(LocalDate.now());
    }

    public void setContexto(Main app, Vehiculo vehiculo) {
        this.app = app;
        this.vehiculo = vehiculo;

        String fechaMatriculacion = vehiculo.getFechaMatriculacion() != null
                ? vehiculo.getFechaMatriculacion().format(FORMATO_FECHA)
                : "-";
        String telefono = (vehiculo.getTelefono() == null || vehiculo.getTelefono().isEmpty())
                ? "-"
                : vehiculo.getTelefono();

        lblDatosVehiculo.setText(
                "Matrícula: " + vehiculo.getMatricula()
                        + "\nTipo: " + vehiculo.getTipo().getEtiqueta()
                        + "\nPropietario: " + vehiculo.getPropietario()
                        + "\nTeléfono: " + telefono
                        + "\nMatriculación: " + fechaMatriculacion
        );

        tablaReparaciones.setItems(vehiculo.getReparaciones());
        actualizarTotales();
    }

    @FXML
    private void onAgregarReparacion() {
        String motivo = txtMotivoRep.getText() == null ? "" : txtMotivoRep.getText().trim();
        String importeTexto = txtImporteRep.getText() == null ? "" : txtImporteRep.getText().trim().replace(',', '.');
        LocalDate fecha = dpFechaRep.getValue() != null ? dpFechaRep.getValue() : LocalDate.now();

        if (motivo.isEmpty() || importeTexto.isEmpty()) {
            lblErrorRep.setText("Indica el motivo y el importe.");
            return;
        }

        try {
            double importe = Double.parseDouble(importeTexto);
            if (importe <= 0) {
                lblErrorRep.setText("El importe debe ser mayor que 0.");
                return;
            }
            vehiculo.agregarReparacion(fecha, motivo, importe);
            txtMotivoRep.clear();
            txtImporteRep.clear();
            lblErrorRep.setText("");
            actualizarTotales();
            tablaReparaciones.refresh();
        } catch (NumberFormatException ex) {
            lblErrorRep.setText("Introduce un importe numérico válido.");
        }
    }

    @FXML
    private void onVolverPrincipal() {
        app.mostrarVentanaPrincipal();
    }

    private void actualizarTotales() {
        lblTotalesVehiculo.setText(String.format(
                Locale.forLanguageTag("es-ES"),
                "Reparaciones: %d | Coste total: %.2f €",
                vehiculo.getNumeroReparaciones(),
                vehiculo.getCosteTotal()));
    }
}
