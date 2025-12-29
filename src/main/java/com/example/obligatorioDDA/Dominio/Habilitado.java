package com.example.obligatorioDDA.Dominio;
    public class Habilitado extends EstadoPropietarioAbstracto {
    public Habilitado() {
        super("Habilitado");
    }
    
    @Override
    public boolean aplicaBonificaciones() {
        return true;
    }
    
}
