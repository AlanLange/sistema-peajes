package com.example.obligatorioDDA.Dominio;

import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
public class CategoriaVehiculo {
    private String nombre;

    public CategoriaVehiculo(String nombre) {
    
    this.nombre = nombre;
    }
    
}
