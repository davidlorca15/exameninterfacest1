package com.cesur.taller.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.EnumMap;
import java.util.Map;

public class Taller {

    private final ObservableList<Vehiculo> vehiculos = FXCollections.observableArrayList();

    public ObservableList<Vehiculo> getVehiculos() {
        return vehiculos;
    }

    public void agregarVehiculo(Vehiculo vehiculo) {
        vehiculos.add(vehiculo);
    }

    public void eliminarVehiculo(Vehiculo vehiculo) {
        vehiculos.remove(vehiculo);
    }

    public Map<TipoVehiculo, Integer> contarPorTipo() {
        Map<TipoVehiculo, Integer> conteo = new EnumMap<>(TipoVehiculo.class);
        for (TipoVehiculo tipo : TipoVehiculo.values()) {
            conteo.put(tipo, 0);
        }
        for (Vehiculo v : vehiculos) {
            conteo.put(v.getTipo(), conteo.get(v.getTipo()) + 1);
        }
        return conteo;
    }

    public double getTotalFacturado() {
        double total = 0.0;
        for (Vehiculo v : vehiculos) {
            total += v.getCosteTotal();
        }
        return total;
    }
}