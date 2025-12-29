package com.example.obligatorioDDA.Dominio;

import java.util.List;

public class Exonerado extends BonificacionAbstracto {
    public Exonerado() {
        super("Exonerado");
    }
    
    @Override
     public double calcularDescuento(Transito t, Propietario p, List<Transito> prevDia) {
        return t.getTarifa().getMonto(); // devuelve el 100% de la tarifa
    }
}