package com.example.obligatorioDDA.Mappers;

import java.util.ArrayList;
import java.util.List;

import com.example.obligatorioDDA.DTOs.TarifaDTO;
import com.example.obligatorioDDA.Dominio.Tarifa;

public class TarifaMapper {
    
    public static TarifaDTO tarifaToDTO(Tarifa tarifa) {
        return new TarifaDTO(
                (int) tarifa.getMonto(),
                tarifa.getCategoria().getNombre()
        );
    }
    public static List<TarifaDTO> tarifasToDTO(List<Tarifa> tarifas) {
        List<TarifaDTO> res = new ArrayList<>();
        for (Tarifa t : tarifas) {
            res.add(tarifaToDTO(t));
        }
        return  res;
    }
}
