package com.example.obligatorioDDA.Dominio;

import java.util.List;

public class Frecuente extends BonificacionAbstracto {
    private final double porcentaje;
    private final int umbralDiario = 2;

    public Frecuente() {
        super("Frecuente");
        this.porcentaje = 0.50;
    }

    @Override
    public double calcularDescuento(Transito t, Propietario p, List<Transito> prevDia) {
        int numeroDeEsteTransitoHoy = prevDia.size();
        if (numeroDeEsteTransitoHoy >= umbralDiario) {
            return t.getTarifa().getMonto() * porcentaje;
        }
        return 0.0;
    }
}

