package com.example.obligatorioDDA.Dominio;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

import com.example.obligatorioDDA.Dominio.eventos.Observable;
import com.example.obligatorioDDA.Dominio.eventos.ObservableConcreto;
import com.example.obligatorioDDA.Dominio.eventos.Observador;
import com.example.obligatorioDDA.excepciones.SistemaPeajesException;

@Getter
@Setter
public class Propietario extends Usuario implements Observable {
    private double saldoActual;
    private double saldoMinimo;
    private EstadoPropietario estadoActual;
    private List<Vehiculo> vehiculos = new ArrayList<Vehiculo>();
    private List<AsignacionBonificacion> bonificaciones = new ArrayList<AsignacionBonificacion>();
    private List<Notificacion> notificaciones = new ArrayList<Notificacion>();
    private List<Transito> transitos = new ArrayList<Transito>();
    private ObservableConcreto observable = new ObservableConcreto();

    public enum Eventos {
        notificacionesBorradas, estadoPropietarioCambiado, bonificacionAsignada, nuevoTransitoRegistrado
    }

    public Propietario(String ci, String nombre, String contrasenia, double saldoMinimo, double saldoActual,
            EstadoPropietario estado) {
        super(ci, nombre, contrasenia);
        this.saldoActual = saldoActual;
        this.saldoMinimo = saldoMinimo;
        this.estadoActual = estado;

    }

    public String getNombreEstado() {
        return this.estadoActual.getNombre();
    }

    public Boolean puedeIngresar() {
        return this.estadoActual.puedeIngresar();
    }

    public boolean puedeRealizarTransito() throws SistemaPeajesException {
        return this.estadoActual.puedeRealizarTransito();
    }

    public void borrarNotificaciones() {
        if (notificaciones == null || notificaciones.isEmpty())
            return;
        notificaciones.clear();
    }

    public void agregarVehiculo(Vehiculo v) {
        vehiculos.add(v);
    }

    public void agregarBonificacion(AsignacionBonificacion b) {
        bonificaciones.add(b);
    }

    public void agregarNotificacion(Notificacion n) {
        for (int i = 0; i < notificaciones.size(); i++) {
            if (n.compareTo(notificaciones.get(i)) > 0) {
                notificaciones.add(i, n);
                return;
            }
        }
        notificaciones.add(n);
    }

    public void agregarTransito(Transito n) {
        for (int i = 0; i < transitos.size(); i++) {
            if (n.compareTo(transitos.get(i)) > 0) {
                transitos.add(i, n);
                return;
            }
        }
        transitos.add(n);
    }

    public boolean tieneBonificacionEnPuesto(Puesto puesto) {
        for (AsignacionBonificacion asignacion : bonificaciones) {
            if (asignacion.esPara(puesto)) { // Delega en el experto
                return true;
            }
        }
        return false;
    }

    public void debitar(double montoRecibido) throws SistemaPeajesException {
        if (saldoActual < montoRecibido) {
            throw new SistemaPeajesException("Saldo insuficiente");
        }
        this.saldoActual -= montoRecibido;
        enviarMensaje();

    }

    private void enviarMensaje() {
        if (saldoActual < saldoMinimo) {
            Notificacion notificacion = new Notificacion("Su saldo ha bajado del mínimo establecido.",
                    LocalDateTime.now());
            agregarNotificacion(notificacion);
        }
    }

    public Vehiculo buscarMatricula(String matricula) {
        if (matricula == null) {
            return null;
        }

        for (Vehiculo v : vehiculos) {
            String mat = v.getMatricula();
            if (mat != null && mat.equalsIgnoreCase(matricula.trim())) {
                return v;
            }
        }
        return null;
    }

    public boolean esPropietario(Vehiculo vehiculo) {
        boolean es = false;
        for (Vehiculo v : vehiculos) {
            if (v.equals(vehiculo)) {
                es = true;
            }
        }
        return es;
    }

    public Bonificacion getBonificacionPara(Puesto puesto) {
        if (estadoActual.aplicaBonificaciones()) {
            for (AsignacionBonificacion as : bonificaciones) {
                if (as.esPara(puesto)) {
                    return as.getBonificacion();
                }
            }
        }
        return null;
    }

    @Override
    public void agregarObservador(Observador o) {
        observable.agregarObservador(o);
    }

    @Override
    public void quitarObservador(Observador o) {
        observable.quitarObservador(o);
    }

    public void notificarObservadores(Eventos evento) {
        observable.avisar(evento.name(), this);
    }

    public boolean permiteNotificaciones() {
        return this.estadoActual.permiteNotificaciones();
    }

    public void notificarTransito(Puesto puesto, Vehiculo vehiculo, LocalDateTime fecha) {
        String mensaje = " Pasaste por el puesto: " + puesto.getNombre() +
                " con el vehículo: " + vehiculo.getMatricula();
        Notificacion notificacion = new Notificacion(mensaje, fecha);
        agregarNotificacion(notificacion);
    }

    public void cambiarEstado(EstadoPropietario nuevoEstado) throws SistemaPeajesException {
        if (this.estadoActual.getNombre().equals(nuevoEstado.getNombre())) {
            throw new SistemaPeajesException(
                    "El propietario ya está en estado " + nuevoEstado.getNombre());
        }
        this.estadoActual = nuevoEstado;
        notificarCambioEstado(nuevoEstado);
        notificarObservadores(Eventos.estadoPropietarioCambiado);
    }

    private void notificarCambioEstado(EstadoPropietario estado) {
        String mensaje = "Se ha cambiado tu estado en el sistema. Tu estado actual es: "
                + estado.getNombre();
        agregarNotificacion(new Notificacion(mensaje, LocalDateTime.now()));
    }
}
