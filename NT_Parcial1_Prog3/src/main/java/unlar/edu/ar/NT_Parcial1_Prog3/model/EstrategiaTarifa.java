package unlar.edu.ar.NT_Parcial1_Prog3.model;

public interface EstrategiaTarifa {
    double calcularCosto(int minutos, double tarifaBaseVehiculo);
    String obtenerNombreEstrategia();
}