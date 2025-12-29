package com.example.obligatorioDDA.Servicios;

import com.example.obligatorioDDA.Dominio.*;
import com.example.obligatorioDDA.excepciones.SistemaPeajesException;
import java.util.List;
import java.time.LocalDateTime;

public class Fachada{
    private static final Fachada instancia = new Fachada();
    private final ServicioUsuarios servicioUsuarios;
    private final ServicioPropietario servicioPropietario;
    private final ServicioEstados servicioEstados;
    private final ServicioPuestos servicioPuestos;
    private final ServicioBonificaciones servicioBonificaciones;
    private final ServicioTransitos servicioTransitos;

    private Fachada(){
        servicioUsuarios = ServicioUsuarios.getInstancia();
        servicioPropietario = ServicioPropietario.getInstancia();
        servicioEstados = ServicioEstados.getInstancia();
        servicioPuestos = ServicioPuestos.getInstancia();
        servicioBonificaciones = ServicioBonificaciones.getInstancia();
        servicioTransitos = ServicioTransitos.getInstancia();
    }

    public static Fachada getInstancia() {
        return instancia;
    }

    public Propietario LoginPropietario(String ci, String contrasenia) {
        return servicioUsuarios.LoginPropietario(ci, contrasenia);
    }

    public Administrador LoginAdministrador(String ci, String contrasenia) {
        return servicioUsuarios.LoginAdministrador(ci, contrasenia);
    }

    public Propietario obtenerPropietarioPorCi(String ci) throws SistemaPeajesException {
        return servicioPropietario.obtenerPropietarioPorCi(ci);
    }

    public void borrarNotificacionesDePropietario(Propietario propietario) {
        servicioPropietario.borrarNotificacionesDePropietario(propietario);
    }

    public void cambiarEstadoPropietario(String ci, EstadoPropietario estado) throws SistemaPeajesException {
        servicioPropietario.cambiarEstadoPropietario(ci, estado);
    }

    public List<EstadoPropietario> getListaEstados() {
        return servicioEstados.getListaEstados();
    }

    public EstadoPropietario obtenerEstadoPorNombre(String nombre) {
        return servicioEstados.obtenerEstadoPorNombre(nombre);
    }

    public List<Puesto> obtenerTodosLosPuestos() throws SistemaPeajesException {
        return servicioPuestos.obtenerTodosLosPuestos();
    }

    public Puesto obtenerPuestoPorId(int id) throws SistemaPeajesException {
        return servicioPuestos.obtenerPuestoPorId(id);
    }

    public List<Bonificacion> obtenerTodasLasBonificaciones() throws SistemaPeajesException {
        return servicioBonificaciones.obtenerTodasLasBonificaciones();
    }

    public Bonificacion obtenerBonificacionPorNombre(String nombre) throws SistemaPeajesException {
        return servicioBonificaciones.obtenerBonificacionPorNombre(nombre);
    }

    public List<AsignacionBonificacion> obtenerAsignacionesDeBonificacionesDePropietario(String ci)
            throws SistemaPeajesException {
        return servicioPropietario.obtenerAsignacionesDeBonificacionesDePropietario(ci);
    }

    public void asignarBonificacionAPropietario(String ci, Bonificacion bonificacion, Puesto puesto)
            throws SistemaPeajesException {
        servicioPropietario.asignarBonificacionAPropietario(ci, bonificacion, puesto);
    }

    public List<Tarifa> obtenerTarifasPorPuesto(int puestoId) throws SistemaPeajesException {
        return servicioPuestos.obtenerTarifasPorPuesto(puestoId);
    }

    public Transito EmularTransito(Vehiculo vehiculo, Puesto puesto, Tarifa tarifa, Propietario propietario,
            Bonificacion bonificacion, LocalDateTime fechaHora) throws SistemaPeajesException {
        return servicioTransitos.EmularTransito(vehiculo, puesto, tarifa, propietario, bonificacion,
                fechaHora);
    }

    public Vehiculo obtenerVehiculoPorMatricula(String matricula) throws SistemaPeajesException {
        return servicioPropietario.obtenerVehiculoPorMatricula(matricula);
    }
    
    public Propietario obtenerPropietarioPorVehiculo(Vehiculo vehiculo) throws SistemaPeajesException {
        return servicioPropietario.obtenerPropietarioDeVehiculo(vehiculo);
    }

    public Bonificacion obtenerBonificacionParaTransito(Propietario propietario, Puesto puesto) throws SistemaPeajesException {
        return servicioPropietario.obtenerBonificacionParaTransito(propietario, puesto);
    }

}
