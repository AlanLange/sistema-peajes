package com.example.obligatorioDDA.Servicios;

import com.example.obligatorioDDA.DatosDePrueba;
import com.example.obligatorioDDA.Dominio.Propietario;
import com.example.obligatorioDDA.Dominio.Puesto;
import com.example.obligatorioDDA.Dominio.AsignacionBonificacion;
import com.example.obligatorioDDA.Dominio.Bonificacion;
import com.example.obligatorioDDA.Dominio.BonificacionNula;
import com.example.obligatorioDDA.Dominio.EstadoPropietario;
import com.example.obligatorioDDA.Dominio.Vehiculo;
import java.util.List;
import com.example.obligatorioDDA.excepciones.SistemaPeajesException;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ServicioPropietario {
    private List<Propietario> propietarios;
    private static ServicioPropietario instancia = null;

    private ServicioPropietario() {
        propietarios = DatosDePrueba.cargarPropietarios();
    }

    protected static ServicioPropietario getInstancia() {
        if (instancia == null) {
            instancia = new ServicioPropietario();
        }
        return instancia;
    }

    protected Propietario obtenerPropietarioPorCi(String ci) throws SistemaPeajesException {

        for (Propietario p : propietarios) {
            if (p.getCi().equals(ci)) {
                return p;
            }
        }
        throw new SistemaPeajesException("No existe el propietario");
    }

    protected void borrarNotificacionesDePropietario(Propietario propietario) {
        propietario.borrarNotificaciones();
        propietario.notificarObservadores(Propietario.Eventos.notificacionesBorradas);
    }

    protected void cambiarEstadoPropietario(String ci, EstadoPropietario estado) throws SistemaPeajesException {
        Propietario p = obtenerPropietarioPorCi(ci);
        p.cambiarEstado(estado);
    }

    protected List<AsignacionBonificacion> obtenerAsignacionesDeBonificacionesDePropietario(String ci)
            throws SistemaPeajesException {
        Propietario propietario = obtenerPropietarioPorCi(ci);
        if (propietario == null) {
            throw new SistemaPeajesException("El propietario no puede ser nulo.");
        }
        if (propietario.getBonificaciones() == null || propietario.getBonificaciones().isEmpty()) {
            throw new SistemaPeajesException("El propietario no tiene bonificaciones asignadas.");
        }
        return propietario.getBonificaciones();
    }

    protected void asignarBonificacionAPropietario(String ci, Bonificacion bonificacion, Puesto puesto)
            throws SistemaPeajesException {
        Propietario propietario = obtenerPropietarioPorCi(ci);
        if (propietario.getEstadoActual().getNombre() == "Deshabilitado") {
            throw new SistemaPeajesException("El propietario esta deshabilitado. No se pueden asignar bonificaciones");
        }
        if (propietario.tieneBonificacionEnPuesto(puesto)) {
            throw new SistemaPeajesException("Ya tiene una bonificación asignada para ese puesto");
        }

        AsignacionBonificacion asignacion = new AsignacionBonificacion(puesto, bonificacion);
        propietario.agregarBonificacion(asignacion);
        propietario.notificarObservadores(Propietario.Eventos.bonificacionAsignada);
    }

    protected Vehiculo obtenerVehiculoPorMatricula(String matricula) throws SistemaPeajesException {
        for (Propietario p : propietarios) {
            Vehiculo encontrado = p.buscarMatricula(matricula);
            if (encontrado != null) {
                return encontrado;
            }
        }
        throw new SistemaPeajesException("No se encontro el vehiculo con la matricula ingresada");
    }

    protected Propietario obtenerPropietarioDeVehiculo(Vehiculo vehiculo) throws SistemaPeajesException {
        Propietario propietario = null;
        for (Propietario p : propietarios) {
            if (p.esPropietario(vehiculo)) {
                propietario = p;
            }
        }
        if (propietario == null) {
            throw new SistemaPeajesException("No se encontro el propietario del vehiculo");
        }
        return propietario;
    }

    protected Bonificacion obtenerBonificacionParaTransito(Propietario propietario, Puesto puesto) {
        Bonificacion bonificacion = propietario.getBonificacionPara(puesto);
        if (bonificacion == null) {
            return new BonificacionNula();
        }
        return bonificacion;
    }

}
