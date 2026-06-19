package unlar.edu.ar.NT_Parcial1_Prog3.model;

public class TarifaHoraPico implements EstrategiaTarifa {
    @Override
    public double calcularCosto(int minutos, double tarifaBaseVehiculo) {
        double costoBase = minutos * tarifaBaseVehiculo;
        return costoBase * 1.40;
    }

    @Override
    public String obtenerNombreEstrategia() {
        return "HORA_PICO";
    }
}