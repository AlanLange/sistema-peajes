package com.example.obligatorioDDA.Dominio;

public class Penalizado extends EstadoPropietarioAbstracto {
    public Penalizado() {
        super("Penalizado");
    }
    
    
    @Override
    public boolean permiteNotificaciones() {
        return  false;
    }
    
    @Override
    public boolean puedeRealizarTransito() {
        return true;
    }
}