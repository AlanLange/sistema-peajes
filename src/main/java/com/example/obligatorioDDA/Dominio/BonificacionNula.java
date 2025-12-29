package com.example.obligatorioDDA.Dominio;
import java.util.List;

public class BonificacionNula extends BonificacionAbstracto {
    public BonificacionNula() {
         super("BonificacionNula"); 
        }
    @Override
    public double calcularDescuento(Transito t, Propietario p, List<Transito> prevDia) {
         return 0.0; 
        }
    
}
