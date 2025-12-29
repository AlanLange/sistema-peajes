package com.example.obligatorioDDA.Dominio;

public class Deshabilitado extends EstadoPropietarioAbstracto {
    public Deshabilitado() {
        super("Deshabilitado");
    }
    

   @Override
   public boolean puedeIngresar() {
       return false;
   }
   @Override
   public boolean puedeRealizarTransito() {
         return false;
   }

  
}
