package com.example.obligatorioDDA.Dominio;

import java.time.DayOfWeek;
import java.util.List;

public class Trabajador extends BonificacionAbstracto {

    // 80%^ de descuento
    private final double porcentaje;

    public Trabajador() {
        super("Trabajador");
        this.porcentaje = 0.80;
    }

    @Override
    public double calcularDescuento(Transito t,
                                    Propietario p,
                                    List<Transito> transitosPreviosDelDia) {

        DayOfWeek d = t.getFechaHora().getDayOfWeek();
        boolean esDiaHabil = d != DayOfWeek.SATURDAY && d != DayOfWeek.SUNDAY;

        if (esDiaHabil) {
            return t.getTarifa().getMonto() * porcentaje;
        }
        return 0.0;
    }
}
