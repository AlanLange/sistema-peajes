package com.example.obligatorioDDA.Mappers;

import com.example.obligatorioDDA.Dominio.AsignacionBonificacion;
import com.example.obligatorioDDA.DTOs.BonificacionAsignadaDTO;
import java.util.ArrayList;
import java.util.List;

public final class AsignacionBonificacionMapper {

    private AsignacionBonificacionMapper() { }

    public static BonificacionAsignadaDTO asignacionBonificacionToDTO(AsignacionBonificacion b) {
        return new BonificacionAsignadaDTO(
                b.getBonificacion().getNombre(),
                b.getPuesto().getNombre(),
                b.getFechaAsignada()
        );
    }

    public static List<BonificacionAsignadaDTO> asignacionesBonificacionToDTO(
            List<AsignacionBonificacion> asignaciones) {

        List<BonificacionAsignadaDTO> res = new ArrayList<>();
        for (AsignacionBonificacion b : asignaciones) {
            res.add(asignacionBonificacionToDTO(b));
        }
        return res;
    }
}

