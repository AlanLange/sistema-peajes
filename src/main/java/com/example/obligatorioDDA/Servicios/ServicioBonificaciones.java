

package com.example.obligatorioDDA.Servicios;
import java.util.ArrayList;
import java.util.List;

import com.example.obligatorioDDA.Dominio.Bonificacion;
import com.example.obligatorioDDA.excepciones.SistemaPeajesException;
import com.example.obligatorioDDA.DatosDePrueba;



public class ServicioBonificaciones {
    private static final ServicioBonificaciones instancia = new ServicioBonificaciones();
    private List<Bonificacion> listaBonificaciones = new ArrayList<Bonificacion>();
    
    private ServicioBonificaciones() {
        listaBonificaciones = DatosDePrueba.cargarBonificaciones();
    }

    protected static ServicioBonificaciones getInstancia() {
        return instancia;
    }

protected List<Bonificacion> obtenerTodasLasBonificaciones() throws SistemaPeajesException {
        if( listaBonificaciones.isEmpty()) {
            throw new SistemaPeajesException("No hay bonificaciones disponibles en el sistema.");
        }
        return listaBonificaciones;
    }
    protected  Bonificacion obtenerBonificacionPorNombre(String nombre) throws SistemaPeajesException {
        for (Bonificacion b : listaBonificaciones) {
            if (b.getNombre().equals(nombre)) {
                return b;
            }
        }
        throw new SistemaPeajesException("Debe especificar una bonificación" );
    }

}