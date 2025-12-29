package com.example.obligatorioDDA.Mappers;
import com.example.obligatorioDDA.Dominio.Propietario;
import com.example.obligatorioDDA.DTOs.HeaderPropietarioDTO;
import com.example.obligatorioDDA.DTOs.PropietarioDTO;

public final class PropietarioMapper {

    private PropietarioMapper() { }

    public static HeaderPropietarioDTO propietarioToHeaderPropietarioDTO(Propietario p) {
        return new HeaderPropietarioDTO(
                p.getNombre(),
                p.getEstadoActual().getNombre(),
                p.getSaldoActual()
        );
    }
    public static PropietarioDTO propietarioToPropietarioDTO(Propietario p) {
        return new PropietarioDTO(
                p.getNombre(),
                p.getEstadoActual().getNombre()
                        );
    }

    // Si algún día necesitás un PropietarioDTO genérico:
    // public static PropietarioDTO propietarioToPropietarioDTO(Propietario p) { ... }
}

