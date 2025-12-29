package com.example.obligatorioDDA.DTOs;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter @AllArgsConstructor
public class TableroPropietarioDTO {
    private HeaderPropietarioDTO header;
    private List<BonificacionAsignadaDTO> bonificaciones;
    private List<VehiculoResumenDTO> vehiculos;
    private List<TransitoDTO> transitos;
    private List<NotificacionDTO> notificaciones;
}
