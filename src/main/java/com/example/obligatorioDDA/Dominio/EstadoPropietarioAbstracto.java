package com.example.obligatorioDDA.Dominio;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class EstadoPropietarioAbstracto implements EstadoPropietario {
    protected String nombre;
    
    public EstadoPropietarioAbstracto(String nombre){ 
        this.nombre = nombre;
    }

    @Override
    public String getNombre() {
        return this.nombre;
    }
    @Override
    public boolean puedeIngresar() {
        return true;
    }
    @Override
    public boolean aplicaBonificaciones(){
        return false;

    }

    @Override
    public boolean permiteNotificaciones(){
        return true;
    }

   @Override
public boolean puedeRealizarTransito(){
    return true;
}

    
    
}