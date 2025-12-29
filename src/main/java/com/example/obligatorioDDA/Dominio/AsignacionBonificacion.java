package com.example.obligatorioDDA.Dominio;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
public class AsignacionBonificacion {
    private Puesto puesto;
    private Bonificacion bonificacion;
    private LocalDateTime fechaAsignada;
    public AsignacionBonificacion(Puesto puesto, Bonificacion bonificacion) {
        this.puesto = puesto;
        this.bonificacion = bonificacion;
        this.fechaAsignada = LocalDateTime.now();
    }

    /**
     * Método Experto: AsignacionBonificacion conoce su puesto y puede verificar si es para un puesto dado.
     * Evita acceso a datos internos: as.getPuesto().getId() == puesto.getId()
     */
    public boolean esPara(Puesto puesto) {
        return this.puesto.getId() == puesto.getId();
    }

}