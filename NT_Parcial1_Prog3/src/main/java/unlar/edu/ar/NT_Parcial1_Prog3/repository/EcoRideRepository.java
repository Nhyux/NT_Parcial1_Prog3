package unlar.edu.ar.NT_Parcial1_Prog3.repository;

import org.springframework.stereotype.Repository;
import unlar.edu.ar.NT_Parcial1_Prog3.model.Estacion;
import unlar.edu.ar.NT_Parcial1_Prog3.model.Usuario;
import unlar.edu.ar.NT_Parcial1_Prog3.model.Vehiculo;

import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;


@Repository
public class EcoRideRepository {
    private final List<Estacion> estaciones = new ArrayList<>();
    private final List<Usuario> usuarios = new ArrayList<>();
    private final Map<String, Vehiculo> vehiculosPorPatente = new HashMap<>();


    public List<Estacion> getEstaciones() {
        return estaciones;
    }

    public List<Usuario> getUsuarios() {
        return usuarios;
    }   

    public void agregarEstacion(Estacion estacion) {
        estaciones.add(estacion);
        for (int i = 0; i < estacion.getListaVehiculos().size(); i++) {
            Vehiculo vehiculo = estacion.getListaVehiculos().get(i);
            vehiculosPorPatente.put(vehiculo.getPatente(), vehiculo);
        }
    }
    public void agregarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public Vehiculo buscarPorPatente(String patente) {
        return vehiculosPorPatente.get(patente);
    }

    public List<Vehiculo> getListaVehiculos() {
        return new ArrayList<>(vehiculosPorPatente.values());
    }

    public List<String> deduplicarAlertas(List<String> reportesDuplicados) {
        if (reportesDuplicados == null) {
            return new ArrayList<>();
        }
        Set<String> yaVistos = new HashSet<>();
        List<String> reportesLimpios = new ArrayList<>();
        for (int i = 0; i < reportesDuplicados.size(); i++) {
            String reporte = reportesDuplicados.get(i);
            if (yaVistos.add(reporte)) {
                reportesLimpios.add(reporte);
            }
        }
        return reportesLimpios;
    }
}