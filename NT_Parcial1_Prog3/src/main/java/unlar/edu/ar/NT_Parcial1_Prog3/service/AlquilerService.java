package unlar.edu.ar.NT_Parcial1_Prog3.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import unlar.edu.ar.NT_Parcial1_Prog3.model.Usuario;
import unlar.edu.ar.NT_Parcial1_Prog3.model.Estacion;
import unlar.edu.ar.NT_Parcial1_Prog3.model.Vehiculo;
import unlar.edu.ar.NT_Parcial1_Prog3.model.EstrategiaTarifa;
import unlar.edu.ar.NT_Parcial1_Prog3.model.TarifaEstandar;
import unlar.edu.ar.NT_Parcial1_Prog3.repository.EcoRideRepository;

import java.util.Collections;
import java.util.List;

    
@Service
public class AlquilerService {

    @Autowired
    private EcoRideRepository repository;

    @Autowired
    private FabricaPagos fabricaPagos;

    private EstrategiaTarifa estrategiaTarifaActual = new TarifaEstandar();

    public void cambiarEstrategiaTarifa(EstrategiaTarifa nuevaEstrategia) {
        if (nuevaEstrategia == null) {
            this.estrategiaTarifaActual = nuevaEstrategia;
        }
    }
    public Vehiculo procesarDesbloqueo(String idUsuario, String patente, String metodoPago) {
       Vehiculo vehiculoEncontrado = repository.buscarPorPatente(patente);
    if (vehiculoEncontrado == null) {
        throw new RuntimeException("Vehículo con patente " + patente + " no encontrado.");
    }

    if(!vehiculoEncontrado.getEstado().equals("EN_ESPERA")) {
        throw new RuntimeException("El vehículo con patente " + patente + " no está disponible para alquilar.");
    }

    if (vehiculoEncontrado.getPorcentajeBateria() < 15) {
        throw new RuntimeException("El vehículo con patente " + patente + " no tiene suficiente batería para alquilar.");
    }

    Usuario usuarioComprador = null;
    List<Usuario> usuarios = repository.getUsuarios();
    for (int i = 0; i < usuarios.size(); i++) {
        Usuario usuario = usuarios.get(i);
        if (usuario.getIdUsuario().equals(idUsuario)) {
            usuarioComprador = usuario;
            break;
        }
    }

    if (usuarioComprador == null) {
        throw new RuntimeException("Usuario con ID " + idUsuario + " no encontrado en el sistema de  EcoRide.");
    }

    double costoBase = vehiculoEncontrado.getTarifaBase();
    double costoFinal = usuarioComprador.calcularTotalConDescuento(costoBase);

    ProcesadorPago procesador = fabricaPagos.obtenerProcesador(metodoPago);
    procesador.procesarCobro(costoFinal);

    vehiculoEncontrado.iniciarViaje();

    List<Estacion> estaciones = repository.getEstaciones();
    for (int i = 0; i < estaciones.size(); i++) {
        Estacion estacion = estaciones.get(i);
        if (estacion.getListaVehiculos().contains(vehiculoEncontrado)) {
            estacion.getListaVehiculos().remove(vehiculoEncontrado);
            break;
        }
    }

    return vehiculoEncontrado;
    }

    public double calcularCostoFinalViaje (Vehiculo vehiculo, int minutos, Usuario usuario) {
        double costoBase = estrategiaTarifaActual.calcularCosto(minutos, vehiculo.getTarifaBase());
        return usuario.calcularTotalConDescuento(costoBase);
    }

    public List<Vehiculo> obtenerFlotaOrdenadaPorBateria() {
        List<Vehiculo> flota = repository.getListaVehiculos();
        Collections.sort(flota);
        return flota;
    }

    public List<Vehiculo>  obtenerFlotaOrdenadaPorCostoBase () {
        List<Vehiculo> flota = repository.getListaVehiculos();
        Collections.sort (flota, new unlar.edu.ar.NT_Parcial1_Prog3.model.VehiculoPorCostoBaseComparator());
        return flota;
    }

}

