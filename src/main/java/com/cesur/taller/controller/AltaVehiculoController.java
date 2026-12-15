package com.cesur.taller.controller;

import com.cesur.taller.Main;
import com.cesur.taller.model.Taller;
import com.cesur.taller.model.TipoVehiculo;
import com.cesur.taller.model.Vehiculo;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.time.LocalDate;

public class AltaVehiculoController {

    private Main app;
    private Taller taller;

    @FXML
    private TextField txtMatricula;

    @FXML
    private ComboBox<TipoVehiculo> cmbTipo;

    @FXML
    private DatePicker dpFechaMatriculacion;

    @FXML
    private TextField txtPropietario;

    @FXML
    private TextField txtTelefono;

    @FXML
    private Label lblError;

    @FXML
    public void initialize() {
        cmbTipo.getItems().setAll(TipoVehiculo.values());
        cmbTipo.setValue(TipoVehiculo.TURISMO);
        dpFechaMatriculacion.setValue(LocalDate.now());

        txtTelefono.textProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null && !newVal.matches("\\d*")) {
                txtTelefono.setText(newVal.replaceAll("[^\\d]", ""));
            }
        });
    }

    public void setContexto(Main app, Taller taller) {
        this.app = app;
        this.taller = taller;
    }

    @FXML
    private void onGuardarVehiculo() {
        String matricula = txtMatricula.getText() == null ? "" : txtMatricula.getText().trim().toUpperCase();
        TipoVehiculo tipo = cmbTipo.getValue();
        String propietario = txtPropietario.getText() == null ? "" : txtPropietario.getText().trim();
        String telefono = txtTelefono.getText() == null ? "" : txtTelefono.getText().trim();
        LocalDate fecha = dpFechaMatriculacion.getValue() != null ? dpFechaMatriculacion.getValue() : LocalDate.now();

        if (matricula.isEmpty() || tipo == null || propietario.isEmpty()) {
            lblError.setText("Matrícula, tipo y propietario son obligatorios.");
            return;
        }
        if (!telefono.isEmpty() && !telefono.matches("\\d+")) {
            lblError.setText("El teléfono solo admite números.");
            return;
        }

        taller.agregarVehiculo(new Vehiculo(matricula, tipo, fecha, propietario, telefono));
        app.mostrarVentanaPrincipal();
    }

    @FXML
    private void onVolverPrincipal() {
        app.mostrarVentanaPrincipal();
    }
}
