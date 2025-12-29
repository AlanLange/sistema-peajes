package com.example.obligatorioDDA.DTOs;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor; import lombok.Getter;
@Getter @AllArgsConstructor
public class BonificacionAsignadaDTO { 
    private String bonificacion; private String puesto; private LocalDateTime fechaAsignada; 
}

