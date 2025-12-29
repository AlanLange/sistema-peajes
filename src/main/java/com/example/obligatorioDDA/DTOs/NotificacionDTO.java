package com.example.obligatorioDDA.DTOs;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class NotificacionDTO {
    private LocalDateTime fechaHora;
    private String mensaje;
}
