package com.example.obligatorioDDA.Dominio;

import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
public abstract class BonificacionAbstracto  implements Bonificacion {
    private String nombre;

    public BonificacionAbstracto(String nombre){
        this.nombre = nombre;
    }
    @Override
    public String getNombre() {
        return this.nombre;
    }   
    
}
