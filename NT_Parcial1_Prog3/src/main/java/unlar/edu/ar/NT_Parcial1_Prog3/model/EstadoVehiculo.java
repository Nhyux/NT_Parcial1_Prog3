package unlar.edu.ar.NT_Parcial1_Prog3.model;

public interface EstadoVehiculo {
    void iniciarViaje(Vehiculo context);
    void finalizarViaje(Vehiculo context);
    void enviarAReparacion(Vehiculo context);
    void resolverReparacion(Vehiculo context);
    String obtenerNombreEstado();
}