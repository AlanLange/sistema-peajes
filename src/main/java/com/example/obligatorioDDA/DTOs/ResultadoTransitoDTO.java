package com.example.obligatorioDDA.DTOs;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
@AllArgsConstructor
public class ResultadoTransitoDTO {
    private String nombrePropietario;
    private String nombreCategoriaVehiculo;
    private String nombreBonficacion;
    private double montoPagado;
    private double saldoRestante;

}
