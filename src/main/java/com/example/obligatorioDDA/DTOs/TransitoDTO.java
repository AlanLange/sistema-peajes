package com.example.obligatorioDDA.DTOs;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor; import lombok.Getter;
@Getter @AllArgsConstructor
public class TransitoDTO {
    private String puesto; 
    private String matricula; 
    private String categoria;
    private double tarifa; 
    private String bonificacion; 
    private double descuento; 
    private double pagado;
    private LocalDateTime fechaHora;
}

