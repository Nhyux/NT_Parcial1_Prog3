package unlar.edu.ar.NT_Parcial1_Prog3.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
public abstract class Vehiculo implements Comparable<Vehiculo> {
    private String patente;
    private int porcentajeBateria;
    private  double tarifaBase;

    @JsonIgnore
    private EstadoVehiculo estadoActual = new EstadoEnEspera();

    public Vehiculo(String patente, int porcentajeBateria, double tarifaBase) {
        this.patente = patente;
        this.porcentajeBateria = porcentajeBateria;
        this.tarifaBase = tarifaBase;
    }

    public String getEstado() {
        return estadoActual.obtenerNombreEstado();
    }

    public void iniciarViaje() {
        estadoActual.iniciarViaje(this);
    }

    public void finalizarViaje() {
        estadoActual.finalizarViaje(this);
    }

    public void enviarAReparacion() {
        estadoActual.enviarAReparacion(this);
    }
    
    public void resolverReparacion() {
        estadoActual.resolverReparacion(this);
    }

    @Override
    public int  compareTo(Vehiculo otro) {
        return Integer.compare(this.porcentajeBateria, otro.porcentajeBateria);
    }
}
