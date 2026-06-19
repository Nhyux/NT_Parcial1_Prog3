package unlar.edu.ar.NT_Parcial1_Prog3.model;

public class TarifaTemporalClimatico implements EstrategiaTarifa {
    @Override
    public double calcularCosto(int minutos, double tarifaBaseVehiculo) {
        return (minutos * tarifaBaseVehiculo) + 150.0;
    }

    @Override
    public String obtenerNombreEstrategia() {
        return "TEMPORAL_CLIMATICO";
    }
}