package com.example.obligatorioDDA.Mappers;

import java.util.ArrayList;
import java.util.List;

import com.example.obligatorioDDA.DTOs.PuestoDTO;
import com.example.obligatorioDDA.Dominio.Puesto;

public class PuestoMapper {

    public static PuestoDTO toDTO(Puesto puesto) {
        return new PuestoDTO(puesto.getId(), puesto.getNombre());
    }

    public static List<PuestoDTO> toDTO(List<Puesto> puestos) {
        List<PuestoDTO> puestosDto = new ArrayList<>();
        for (Puesto p : puestos) {
            PuestoDTO dto = toDTO(p);
            puestosDto.add(dto);
        }
        return puestosDto;
    }
    
    
}
