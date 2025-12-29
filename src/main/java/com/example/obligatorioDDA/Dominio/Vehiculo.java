package com.example.obligatorioDDA.Dominio;

import java.util.List;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.ArrayList;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter

public class Vehiculo {
    private String matricula;
    private String modelo;
    private String color;
    private double totalGastado;
    private CategoriaVehiculo categoriaVehiculo;
    private int cantidadTransitos;
    private List<Transito> transitos = new ArrayList<Transito>();

    public Vehiculo(String matricula, String modelo, String color,
            CategoriaVehiculo categoriaVehiculo) {
        this.matricula = matricula;
        this.modelo = modelo;
        this.color = color;
        this.totalGastado = 0;
        this.categoriaVehiculo = categoriaVehiculo;
        this.cantidadTransitos = transitos.size();
    }
    public void agregarTransito (Transito t){
        transitos.add(t);
        this.cantidadTransitos = transitos.size();
    }

    /**
     * Método Experto: Vehiculo conoce su categoría y puede devolver su nombre.
     * Evita cadenas de getters: vehiculo.getCategoriaVehiculo().getNombre()
     */
    public String obtenerNombreCategoria() {
        return categoriaVehiculo.getNombre();
    }

    public List<Transito> getTransitosPreviosDelDia(LocalDateTime fechaHora) {
    List<Transito> transitosPreviosDia = new ArrayList<Transito>();
    
    LocalDate fechaParametro = fechaHora.toLocalDate();
    
    for (Transito transito : transitos) {
        LocalDate fechaTransito = transito.getFechaHora().toLocalDate();
        
        if (fechaTransito.equals(fechaParametro) && 
            transito.getFechaHora().isBefore(fechaHora)) {
            transitosPreviosDia.add(transito);
        }
    }
    
    return transitosPreviosDia;
}
}