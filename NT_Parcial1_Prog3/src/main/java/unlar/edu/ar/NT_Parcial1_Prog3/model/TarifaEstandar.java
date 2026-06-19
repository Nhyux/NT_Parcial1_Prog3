package unlar.edu.ar.NT_Parcial1_Prog3.model;

public class TarifaEstandar implements EstrategiaTarifa {
    @Override
    public double calcularCosto(int minutos, double tarifaBaseVehiculo) {
        return minutos * tarifaBaseVehiculo;
    }

    @Override
    public String obtenerNombreEstrategia() {
        return "ESTANDAR";
    }
}