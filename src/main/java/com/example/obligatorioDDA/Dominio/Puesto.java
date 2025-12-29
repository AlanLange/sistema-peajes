package com.example.obligatorioDDA.Dominio;

import java.util.List;

import com.example.obligatorioDDA.excepciones.SistemaPeajesException;

import java.util.ArrayList;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Puesto {
    private final int id;
    private String nombre;
    private String direccion;
    private List<Tarifa> listaTarifas = new ArrayList<>();
    private static int ultimaId = 1;

    public Puesto(String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.id = ultimaId++;
    }

    public void agregarTarifa(Tarifa t) {
        listaTarifas.add(t);
    }

    public Tarifa tarifaPara(CategoriaVehiculo categoria) {
        for (Tarifa t : listaTarifas) {
            if (t.getCategoria() == categoria) {
                return t;
            }
        }
        return null;
    }

    public Tarifa tarifaParaOExcepcion(CategoriaVehiculo categoria) throws SistemaPeajesException {
        Tarifa tarifa = tarifaPara(categoria);
        if (tarifa == null) {
            throw new SistemaPeajesException(
                    "No existe una tarifa para la categoría " + categoria.getNombre()
                            + " en el puesto " + this.nombre);
        }
        return tarifa;
    }
}
