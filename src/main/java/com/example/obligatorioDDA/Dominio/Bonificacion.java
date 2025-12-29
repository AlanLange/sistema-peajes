package com.example.obligatorioDDA.Dominio;

import java.util.List;

public interface Bonificacion {
    String getNombre();
    double calcularDescuento(Transito transito, Propietario propietario, List<Transito> transitosPreviosDelDia);
}
