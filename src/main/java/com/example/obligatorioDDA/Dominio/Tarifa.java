package com.example.obligatorioDDA.Dominio;

import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
public class Tarifa {
    private double monto;
    private CategoriaVehiculo categoria;
    public Tarifa(double monto, CategoriaVehiculo categoria) {
        this.monto = monto;
        this.categoria = categoria;
    }
}
