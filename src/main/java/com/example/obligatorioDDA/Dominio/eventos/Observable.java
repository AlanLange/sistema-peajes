package com.example.obligatorioDDA.Dominio.eventos;

public interface Observable {
    public void agregarObservador(Observador o);
    public void quitarObservador(Observador o);
}
