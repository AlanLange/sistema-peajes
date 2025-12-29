package com.example.obligatorioDDA.Servicios;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.example.obligatorioDDA.DatosDePrueba;
import com.example.obligatorioDDA.Dominio.Bonificacion;
import com.example.obligatorioDDA.Dominio.Propietario;
import com.example.obligatorioDDA.Dominio.Puesto;
import com.example.obligatorioDDA.Dominio.Tarifa;
import com.example.obligatorioDDA.Dominio.Transito;
import com.example.obligatorioDDA.Dominio.Vehiculo;
import com.example.obligatorioDDA.excepciones.SistemaPeajesException;

public class ServicioTransitos {
    private static final ServicioTransitos instancia = new ServicioTransitos();
    private List<Transito> transitos;

    private ServicioTransitos() {
        this.transitos = new ArrayList<>();
        for (Propietario p : DatosDePrueba.cargarPropietarios()) {
            if (p.getTransitos() != null) {
                this.transitos.addAll(p.getTransitos());
            }
        }
    }

    public static ServicioTransitos getInstancia() {
        return instancia;
    }

    protected List<Transito> obtenerTransitos() {
        return transitos;
    }

    protected Transito EmularTransito(Vehiculo vehiculo, Puesto puesto, Tarifa tarifa,
            Propietario propietario, Bonificacion bonificacion, LocalDateTime fechaHora) throws SistemaPeajesException {
        if (!propietario.puedeRealizarTransito()) {
            throw new SistemaPeajesException("El propietario del vehículo está "
                    + propietario.getNombreEstado() + ", no puede realizar tránsitos.");
        }
        if (propietario.permiteNotificaciones()) {
            propietario.notificarTransito(puesto, vehiculo, fechaHora);
        }

        Transito t = new Transito(puesto, vehiculo, tarifa, propietario, bonificacion.getNombre(), fechaHora);

        t.calcularMontos(bonificacion, vehiculo.getTransitosPreviosDelDia(fechaHora));

        propietario.debitar(t.getMontoPagado());
        transitos.add(t);
        vehiculo.agregarTransito(t);
        propietario.agregarTransito(t);
        propietario.notificarObservadores(Propietario.Eventos.nuevoTransitoRegistrado);
        return t;
    }

}
