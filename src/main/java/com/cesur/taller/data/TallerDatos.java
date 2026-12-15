package com.cesur.taller.data;

import com.cesur.taller.model.Taller;
import com.cesur.taller.model.TipoVehiculo;
import com.cesur.taller.model.Vehiculo;

import java.time.LocalDate;

public class TallerDatos {

    public static Taller crearTallerInicial() {
        Taller taller = new Taller();

        Vehiculo v1 = new Vehiculo("1234-BCD", TipoVehiculo.TURISMO, LocalDate.of(2020, 3, 15), "Marta Morales", "611223344", "En curso");
        v1.agregarReparacion(LocalDate.of(2025, 1, 10), "Cambio de aceite y filtros", 120.00);
        v1.agregarReparacion(LocalDate.of(2025, 2, 18), "Pastillas de freno delanteras", 165.50);

        Vehiculo v2 = new Vehiculo("5678-FGH", TipoVehiculo.GT, LocalDate.of(2021, 7, 22), "AF Corse", "622334455");
        v2.agregarReparacion(LocalDate.of(2025, 2, 5), "Sustitución de discos y líquido de frenos", 420.00);

        Vehiculo v3 = new Vehiculo("9012-JKL", TipoVehiculo.MOTO, LocalDate.of(2022, 5, 10), "Diego Herrera", "633445566");
        v3.agregarReparacion(LocalDate.of(2025, 3, 2), "Kit de arrastre y tensado de cadena", 190.00);

        Vehiculo v4 = new Vehiculo("3456-MNP", TipoVehiculo.MONOPLAZA, LocalDate.of(2023, 4, 12), "Campos Racing", "644556677");
        v4.agregarReparacion(LocalDate.of(2025, 2, 20), "Cambio de morro y revisión de telemetrías", 680.00);

        Vehiculo v5 = new Vehiculo("7890-QRS", TipoVehiculo.RALLY, LocalDate.of(2019, 9, 1), "Toyota Gazoo Racing", "655667788");
        v5.agregarReparacion(LocalDate.of(2025, 1, 28), "Refuerzo de cárter y alineación de tren", 310.00);

        Vehiculo v6 = new Vehiculo("2468-TVW", TipoVehiculo.TURISMO, LocalDate.of(2022, 11, 4), "Clara Domínguez", "666778899");

        taller.agregarVehiculo(v1);
        taller.agregarVehiculo(v2);
        taller.agregarVehiculo(v3);
        taller.agregarVehiculo(v4);
        taller.agregarVehiculo(v5);
        taller.agregarVehiculo(v6);

        return taller;
    }
}