package com.example.obligatorioDDA.Mappers;

import java.util.ArrayList;
import java.util.List;

import com.example.obligatorioDDA.DTOs.EstadoPropietarioDTO;
import com.example.obligatorioDDA.Dominio.EstadoPropietario;

public class EstadoPropietarioMapper {

    public static EstadoPropietarioDTO toDTO(EstadoPropietario estado) {
        return new EstadoPropietarioDTO(estado.getNombre());
    }

    public static List<EstadoPropietarioDTO> toDTO(List<EstadoPropietario> estados) {
        List<EstadoPropietarioDTO> estadosDto = new ArrayList<>();
        for (EstadoPropietario e : estados) {
            EstadoPropietarioDTO dto = toDTO(e);
            estadosDto.add(dto);
        }
        return estadosDto;
    }
}
