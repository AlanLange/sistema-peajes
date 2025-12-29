package com.example.obligatorioDDA.Dominio.eventos;

import java.util.ArrayList;

public class ObservableConcreto  implements Observable {
    
        private ArrayList<Observador> observadores = new ArrayList<>();

    @Override
    public void agregarObservador(Observador o) {
         if(!observadores.contains(o)){
            observadores.add(o);
        }
    }

    @Override
    public void quitarObservador(Observador o) {
                observadores.remove(o);

    }
    public void avisar(String evento, Observable origen) {
         ArrayList<Observador> copia = new ArrayList<>(observadores);
        for(Observador obs:copia){
            obs.actualizar(evento, origen);
        }
    }
}
