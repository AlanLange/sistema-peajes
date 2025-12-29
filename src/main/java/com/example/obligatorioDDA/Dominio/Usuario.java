package com.example.obligatorioDDA.Dominio;

import lombok.Getter;
@Getter
public abstract class Usuario {
    private String ci;
    private String nombre;
    private String contrasenia;
    

    public Usuario(String ci, String nombre, String contrasenia) {
        this.ci = ci;
        this.nombre = nombre;
        this.contrasenia = contrasenia;
    }

    public Boolean autenticar(String contrasenia) {
        return this.contrasenia.equals(contrasenia);
    }

   
}
