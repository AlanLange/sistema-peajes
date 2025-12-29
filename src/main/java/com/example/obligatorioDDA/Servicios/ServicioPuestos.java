package com.example.obligatorioDDA.Servicios;
import java.util.ArrayList;
import java.util.List;

import com.example.obligatorioDDA.DatosDePrueba;
import com.example.obligatorioDDA.Dominio.Puesto;
import com.example.obligatorioDDA.Dominio.Tarifa;
import com.example.obligatorioDDA.excepciones.SistemaPeajesException;

import lombok.Getter;
import lombok.Setter;
@Getter @Setter

public class ServicioPuestos {
    private static final ServicioPuestos instancia = new ServicioPuestos();
    private List<Puesto> listaPuestos = new ArrayList<>();
    
    private ServicioPuestos() {
        listaPuestos = DatosDePrueba.cargarPuestos();
    }
    
    public static ServicioPuestos getInstancia() {
        return instancia;
    }
    protected Puesto obtenerPuestoPorId(int id) throws SistemaPeajesException {
        for (Puesto p : listaPuestos) {
            if (p.getId() == id) {
                return p;
            }
        }
        throw new SistemaPeajesException("Debe especificar un puesto");
    }
    protected List<Puesto> obtenerTodosLosPuestos() throws SistemaPeajesException {
        if( listaPuestos.isEmpty()) {
            throw new SistemaPeajesException("No hay puestos disponibles en el sistema.");
        }
        return listaPuestos;
    }
    protected List<Tarifa> obtenerTarifasPorPuesto(int puestoId) throws SistemaPeajesException {
        Puesto p = this.obtenerPuestoPorId(puestoId);
        if(p == null) {
            throw new SistemaPeajesException("Puesto no encontrado.");
        }
        return p.getListaTarifas();
    }


}
