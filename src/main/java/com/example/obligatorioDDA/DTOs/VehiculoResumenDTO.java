package com.example.obligatorioDDA.DTOs;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class VehiculoResumenDTO {
    private String matricula;
    private String modelo;
    private String color;
    private int transitos;
    private double montoTotal;
}
