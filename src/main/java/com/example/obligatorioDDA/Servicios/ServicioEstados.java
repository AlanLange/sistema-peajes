package com.example.obligatorioDDA.Servicios;
import java.util.ArrayList;
import java.util.List;
import com.example.obligatorioDDA.Dominio.EstadoPropietario;
import com.example.obligatorioDDA.DatosDePrueba;



public class ServicioEstados {
    private static final ServicioEstados instancia = new ServicioEstados();
    private List<EstadoPropietario> listaEstados = new ArrayList<EstadoPropietario>();
    
    private ServicioEstados() {
        listaEstados = DatosDePrueba.cargarEstados();
    }
    
    public static ServicioEstados getInstancia() {
        return instancia;
    }
    public EstadoPropietario obtenerEstadoPorNombre(String nombre) {
        for (EstadoPropietario estado : listaEstados) {
            if (estado.getNombre().equalsIgnoreCase(nombre)) {
                return estado;
            }
        }
        return null;
    }
    public List<EstadoPropietario> getListaEstados() {
        return listaEstados;
    }
    


    
}
