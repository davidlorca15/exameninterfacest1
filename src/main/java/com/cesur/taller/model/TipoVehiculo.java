package com.cesur.taller.model;

public enum TipoVehiculo {
    TURISMO("Turismo"),
    GT("GT"),
    MOTO("Moto"),
    MONOPLAZA("Monoplaza"),
    RALLY("Rally");


    private final String etiqueta;

    TipoVehiculo(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    public String getEtiqueta() {
        return etiqueta;
    }

    @Override
    public String toString() {
        return etiqueta;
    }
}