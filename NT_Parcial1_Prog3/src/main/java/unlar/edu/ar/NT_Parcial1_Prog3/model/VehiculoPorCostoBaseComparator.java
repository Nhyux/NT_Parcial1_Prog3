package unlar.edu.ar.NT_Parcial1_Prog3.model;

import java.util.Comparator;

public class VehiculoPorCostoBaseComparator implements Comparator<Vehiculo> {
    @Override
    public int compare(Vehiculo v1, Vehiculo v2) {
        return Double.compare(v2.getTarifaBase(), v1.getTarifaBase());
    }
}