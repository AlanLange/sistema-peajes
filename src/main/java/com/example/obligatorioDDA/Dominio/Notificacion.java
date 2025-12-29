package com.example.obligatorioDDA.Dominio;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
public class Notificacion implements Comparable<Notificacion> {
    private String mensaje;
    private LocalDateTime fecha;
    public Notificacion(String mensaje, LocalDateTime fecha) {
        this.mensaje = mensaje;
        this.fecha = fecha;
    }

   @Override
public int compareTo(Notificacion other) {
    return this.getFecha().compareTo(other.getFecha());
}

    
}
