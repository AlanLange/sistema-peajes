package com.example.obligatorioDDA.Mappers;

import java.util.ArrayList;
import java.util.List;

import com.example.obligatorioDDA.DTOs.BonficacionDTO;
import com.example.obligatorioDDA.Dominio.Bonificacion;
public final class BonificacionMapper {

    public static BonficacionDTO bonificacionToDTO(Bonificacion b) {
        return new BonficacionDTO(
                b.getNombre()
        );
    }

    public static List<BonficacionDTO> bonificacionesToDTO(
            List<Bonificacion> bonificaciones) {

        List<BonficacionDTO> res = new ArrayList<>();
        for (Bonificacion b : bonificaciones) {
            res.add(bonificacionToDTO(b));
        }
        return res;
    }
}