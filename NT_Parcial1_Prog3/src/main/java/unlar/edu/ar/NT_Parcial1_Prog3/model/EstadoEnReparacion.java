package unlar.edu.ar.NT_Parcial1_Prog3.model;

public class EstadoEnReparacion implements EstadoVehiculo {
    @Override
    public void iniciarViaje(Vehiculo context) {
        throw new IllegalStateException("El vehiculo esta en reparacion.");
    }
    @Override
    public void finalizarViaje(Vehiculo context) {
        throw new IllegalStateException("El vehiculo no esta en viaje.");
    }
    @Override
    public void enviarAReparacion(Vehiculo context) {
        throw new IllegalStateException("Ya esta en reparacion.");
    }
    @Override
    public void resolverReparacion(Vehiculo context) {
        context.setEstadoActual(new EstadoEnEspera());
    }
    @Override
    public String obtenerNombreEstado() {
        return "EN_REPARACION";
    }
}