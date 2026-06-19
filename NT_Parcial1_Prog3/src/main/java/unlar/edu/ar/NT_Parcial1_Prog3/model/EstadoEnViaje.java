package unlar.edu.ar.NT_Parcial1_Prog3.model;

public class EstadoEnViaje implements EstadoVehiculo {
    @Override
    public void iniciarViaje(Vehiculo context) {
        throw new IllegalStateException("El vehiculo ya esta en viaje.");
    }
    @Override
    public void finalizarViaje(Vehiculo context) {
        context.setEstadoActual(new EstadoEnEspera());
    }
    @Override
    public void enviarAReparacion(Vehiculo context) {
        throw new IllegalStateException("No se puede reparar en viaje.");
    }
    @Override
    public void resolverReparacion(Vehiculo context) {
        throw new IllegalStateException("El vehiculo no esta en reparacion.");
    }
    @Override
    public String obtenerNombreEstado() {
        return "EN_VIAJE";
    }
}