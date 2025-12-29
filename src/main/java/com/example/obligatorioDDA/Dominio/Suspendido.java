
package com.example.obligatorioDDA.Dominio;
public class Suspendido extends EstadoPropietarioAbstracto {
    public Suspendido() {
        super("Suspendido");
    }
    
    
    @Override
    public boolean puedeRealizarTransito() {
        return false;
    }
}
