package com.example.obligatorioDDA.Dominio;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter @Setter
public class Transito implements Comparable<Transito> {

    // Datos básicos del tránsitos
    private Puesto puesto;
    private Vehiculo vehiculo;
    private Tarifa tarifa;
    private LocalDateTime fechaHora;

    // Datos que el servicio completa tras aplicar la bonificación (Strategy)
    // nombre de la bonificación aplicada (Ej.: "Exonerado", "Trabajador", "Frecuente", "Sin bonificación")
    private String bonificacionAplicadaNombre;
    // monto del descuento aplicado (entero)
    private double montoBonificacion;
    // monto final pagado (tarifa - descuento)
    private double montoPagado;

    private final Propietario propietario;

    /**
     * Conveniencia mínima: constructor "del momento".
     * Deja los campos de bonificación sin calcular (los setea el servicio).
     */
    public Transito(Puesto puesto, Vehiculo vehiculo, Tarifa tarifa, Propietario propietario, String bonificacionNombre, LocalDateTime fechaHora) {
        this.puesto = puesto;
        this.vehiculo = vehiculo;
        this.tarifa = tarifa;
        this.fechaHora = LocalDateTime.now();
        this.propietario = propietario;
        this.fechaHora = fechaHora;
        this.bonificacionAplicadaNombre = bonificacionNombre;
        // El servicio seteará luego:
        // bonificacionAplicadaNombre, montoBonificacion, montoPagado 
    }

    public int compareTo(Transito other) {
        return this.getFechaHora().compareTo(other.getFechaHora());
    }

    /**
     * Método Experto: Transito calcula sus propios montos de bonificación y pago.
     * Aplica el principio de Experto en Información - quien tiene los datos hace el cálculo.
     */
    public void calcularMontos(Bonificacion bonificacion, List<Transito> transitosPrevios) {
        this.montoBonificacion = bonificacion.calcularDescuento(this, propietario, transitosPrevios);
        this.montoPagado = tarifa.getMonto() - montoBonificacion;
    }

}
