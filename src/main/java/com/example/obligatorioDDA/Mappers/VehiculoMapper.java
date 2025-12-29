package com.example.obligatorioDDA.Mappers;
import com.example.obligatorioDDA.Dominio.Vehiculo;
import com.example.obligatorioDDA.DTOs.VehiculoResumenDTO;
import java.util.ArrayList;
import java.util.List;
public final class VehiculoMapper {

    private VehiculoMapper() { }

    public static VehiculoResumenDTO vehiculoToVehiculoResumenDTO(Vehiculo v) {
        return new VehiculoResumenDTO(
                v.getMatricula(),
                v.getModelo(),
                v.getColor(),
                v.getCantidadTransitos(),
                v.getTotalGastado()
        );
    }

    public static List<VehiculoResumenDTO> vehiculosToVehiculoResumenDTO(List<Vehiculo> vehiculos) {
        List<VehiculoResumenDTO> res = new ArrayList<>();
        for (Vehiculo v : vehiculos) {
            res.add(vehiculoToVehiculoResumenDTO(v));
        }
        return res;
    }
}

