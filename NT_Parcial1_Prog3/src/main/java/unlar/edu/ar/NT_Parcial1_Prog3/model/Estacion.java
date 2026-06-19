package unlar.edu.ar.NT_Parcial1_Prog3.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;
import java.util.ArrayList;

@Data
@NoArgsConstructor

public class Estacion {

    private String idEstacion;
    private String nombre;
    private List<Vehiculo> listaVehiculos = new ArrayList<>();

    public Estacion(String idEstacion, String nombre) {
        this.idEstacion = idEstacion;
        this.nombre = nombre;
    }

    public List<Vehiculo> getListaVehiculos() {
        if (this.listaVehiculos == null) {
            this.listaVehiculos = new ArrayList<>();
        }
        return listaVehiculos;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
