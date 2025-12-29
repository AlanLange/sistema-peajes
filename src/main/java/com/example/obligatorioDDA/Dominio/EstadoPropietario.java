package com.example.obligatorioDDA.Dominio;

// Interface EstadoPropietario
public interface EstadoPropietario {
    boolean puedeIngresar();
    String getNombre();
    boolean aplicaBonificaciones();
    boolean permiteNotificaciones();
    boolean puedeRealizarTransito();
}
