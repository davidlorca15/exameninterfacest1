package com.cesur.taller.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDate;

public class Vehiculo {

    private String matricula;
    private TipoVehiculo tipo;
    private LocalDate fechaMatriculacion;
    private String propietario;
    private String telefono;
    private String estado;
    private final ObservableList<Reparacion> reparaciones = FXCollections.observableArrayList();

    public static class Reparacion {
        private LocalDate fecha;
        private String motivo;
        private double importe;

        public Reparacion(LocalDate fecha, String motivo, double importe) {
            this.fecha = fecha;
            this.motivo = motivo;
            this.importe = importe;
        }

        public LocalDate getFecha() {
            return fecha;
        }

        public void setFecha(LocalDate fecha) {
            this.fecha = fecha;
        }

        public String getMotivo() {
            return motivo;
        }

        public void setMotivo(String motivo) {
            this.motivo = motivo;
        }

        public double getImporte() {
            return importe;
        }

        public void setImporte(double importe) {
            this.importe = importe;
        }
    }


    public Vehiculo(String matricula, TipoVehiculo tipo, LocalDate fechaMatriculacion, String propietario, String telefono, String estado) {
        this.matricula = matricula;
        this.tipo = tipo;
        this.fechaMatriculacion = fechaMatriculacion;
        this.propietario = propietario;
        this.telefono = telefono;
        this.estado = estado;
    }

    public Vehiculo(String matricula, TipoVehiculo tipo, LocalDate fechaMatriculacion, String propietario, String telefono) {
        this(matricula, tipo, fechaMatriculacion, propietario, telefono, "Pendiente");
    }

    public void agregarReparacion(LocalDate fecha, String motivo, double importe) {
        reparaciones.add(new Reparacion(fecha, motivo, importe));
    }

    public int getNumeroReparaciones() {
        return reparaciones.size();
    }

    public double getCosteTotal() {
        double total = 0.0;
        for (Reparacion r : reparaciones) {
            total += r.getImporte();
        }
        return total;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public TipoVehiculo getTipo() {
        return tipo;
    }

    public void setTipo(TipoVehiculo tipo) {
        this.tipo = tipo;
    }

    public LocalDate getFechaMatriculacion() {
        return fechaMatriculacion;
    }

    public void setFechaMatriculacion(LocalDate fechaMatriculacion) {
        this.fechaMatriculacion = fechaMatriculacion;
    }

    public String getPropietario() {
        return propietario;
    }

    public void setPropietario(String propietario) {
        this.propietario = propietario;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public ObservableList<Reparacion> getReparaciones() {
        return reparaciones;
    }
}