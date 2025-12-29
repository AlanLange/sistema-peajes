package com.example.obligatorioDDA.Mappers;
import com.example.obligatorioDDA.Dominio.Transito;
import com.example.obligatorioDDA.Dominio.Vehiculo;
import com.example.obligatorioDDA.DTOs.ResultadoTransitoDTO;
import com.example.obligatorioDDA.DTOs.TransitoDTO;
import java.util.ArrayList;
import java.util.List;
public final class TransitoMapper {

    private TransitoMapper() { }

    public static TransitoDTO transitoToDTO(Transito t, Vehiculo v) {
        return new TransitoDTO(
                t.getPuesto().getNombre(),
                v.getMatricula(),
                v.getCategoriaVehiculo().getNombre(),
                t.getTarifa().getMonto(),
                t.getBonificacionAplicadaNombre(),
                t.getMontoBonificacion(),
                t.getMontoPagado(),
                t.getFechaHora()
        );
    }

    public static ResultadoTransitoDTO transitoToResultadoDTO(Transito t) {
        return new ResultadoTransitoDTO(
                t.getPropietario().getNombre(),
                t.getVehiculo().getCategoriaVehiculo().getNombre(),
                t.getBonificacionAplicadaNombre(),
                t.getMontoPagado(),
                t.getPropietario().getSaldoActual()
        );
    }

    public static List<TransitoDTO> transitosToDTO(List<Transito> transitos) {
        List<TransitoDTO> res = new ArrayList<>();
            for (Transito t : transitos) {
                res.add(transitoToDTO(t, t.getVehiculo()));
            }
        
        return res;
    }
}

