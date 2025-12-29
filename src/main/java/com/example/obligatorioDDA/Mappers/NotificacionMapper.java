package com.example.obligatorioDDA.Mappers;
import com.example.obligatorioDDA.Dominio.Notificacion;
import com.example.obligatorioDDA.DTOs.NotificacionDTO;
import java.util.ArrayList;
import java.util.List;
public final class NotificacionMapper {

    private NotificacionMapper() { }

    public static NotificacionDTO notificacionToDTO(Notificacion n) {
        return new NotificacionDTO(
                n.getFecha(),
                n.getMensaje()
        );
    }

    public static List<NotificacionDTO> notificacionesToDTO(List<Notificacion> notificaciones) {
        List<NotificacionDTO> res = new ArrayList<>();
        for (Notificacion n : notificaciones) {
            res.add(notificacionToDTO(n));
        }
        return res;
    }
}

