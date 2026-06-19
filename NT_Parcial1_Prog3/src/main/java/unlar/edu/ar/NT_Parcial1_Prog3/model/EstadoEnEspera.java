package unlar.edu.ar.NT_Parcial1_Prog3.model;

public class EstadoEnEspera implements EstadoVehiculo {
    @Override
    public void iniciarViaje(Vehiculo context) {
        context.setEstadoActual(new EstadoEnViaje());
    }
    @Override
    public void finalizarViaje(Vehiculo context) {
        throw new IllegalStateException("El vehiculo ya esta en espera.");
    }
    @Override
    public void enviarAReparacion(Vehiculo context) {
        context.setEstadoActual(new EstadoEnReparacion());
    }
    @Override
    public void resolverReparacion(Vehiculo context) {
        throw new IllegalStateException("El vehiculo no esta en reparacion.");
    }
    @Override
    public String obtenerNombreEstado() {
        return "EN_ESPERA";
    }
}
