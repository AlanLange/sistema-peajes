package com.example.obligatorioDDA.Controladores;

import com.example.obligatorioDDA.Dominio.Administrador;
import com.example.obligatorioDDA.Utiles.Respuesta;
import com.example.obligatorioDDA.excepciones.SistemaPeajesException;

import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/administrador")
public class AdministradorController {

    private Administrador getAdmin(HttpSession sesion) throws SistemaPeajesException {
        return ValidadorSesion.obtenerAdministrador(sesion);
    }

    /**
     * Método auxiliar que valida sesión de administrador y retorna respuesta de navegación.
     * Evita duplicación de código en los métodos de navegación.
     */
    private List<Respuesta> navegarA(HttpSession sesion, String clave, String valor) 
            throws SistemaPeajesException {
        getAdmin(sesion);
        return Respuesta.lista(new Respuesta(clave, valor));
    }

    @GetMapping("/validarSesion")
    public List<Respuesta> validarSesion(HttpSession sesion) throws SistemaPeajesException {
        Administrador admin = getAdmin(sesion);
        String nombreAdmin = admin.getNombre();
        return Respuesta.lista(new Respuesta("adminHeader", nombreAdmin));
    }

    @GetMapping("/irAEmularTransito")
    public List<Respuesta> irAEmularTransito(HttpSession sesion) throws SistemaPeajesException {
        return navegarA(sesion, "irAEmularTransito", "emularTransito.html");
    }

    @GetMapping("/irACambiarEstadoPropietario")
    public List<Respuesta> irACambiarEstadoPropietario(HttpSession sesion) throws SistemaPeajesException {
        return navegarA(sesion, "irACambiarEstadoPropietario", "cambiarEstadoPropietario.html");
    }

    @GetMapping("/irAAsignarBonificacion")
    public List<Respuesta> irAAsignarBonificacion(HttpSession sesion) throws SistemaPeajesException {
        return navegarA(sesion, "irAAsignarBonificacion", "asignarBonificacion.html");
    }
}
