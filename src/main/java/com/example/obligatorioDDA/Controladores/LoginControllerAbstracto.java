package com.example.obligatorioDDA.Controladores;

import com.example.obligatorioDDA.Dominio.Usuario;
import com.example.obligatorioDDA.Servicios.Fachada;
import com.example.obligatorioDDA.Utiles.Respuesta;
import com.example.obligatorioDDA.excepciones.SistemaPeajesException;

import jakarta.servlet.http.HttpSession;
import java.util.List;

/**
 * Template Method Pattern para el proceso de login.
 * Define el esqueleto del algoritmo de autenticación, delegando los pasos específicos
 * a las subclases concretas.
 */
public abstract class LoginControllerAbstracto<T extends Usuario> {
    
    protected static final String S_SESION = "sesion";
    protected final Fachada fachada = Fachada.getInstancia();

    /**
     * Template Method: Define el algoritmo completo del proceso de login.
     * Los pasos específicos son implementados por las subclases.
     */
    public final List<Respuesta> procesarLogin(
            HttpSession sesion,
            String ci,
            String contrasenia) throws SistemaPeajesException {
        
        if (verificarSesionExistente(sesion)) {
            return Respuesta.lista(new Respuesta("yaEstaLogueado", "Ud. Ya está logueado"));
        }
        
        T usuario = autenticar(ci, contrasenia);
        
        if (usuario == null) {
            throw new SistemaPeajesException(getMensajeError());
        }
        
        guardarEnSesion(sesion, usuario);
        sesion.setAttribute(S_SESION, usuario);
        
        return Respuesta.lista(new Respuesta("loginExitoso", getUrlRedireccion()));
    }

  
    protected boolean verificarSesionExistente(HttpSession sesion) {
        return false;
    }

    
    protected abstract T autenticar(String ci, String contrasenia);

   
    protected abstract void guardarEnSesion(HttpSession sesion, T usuario);

    protected abstract String getMensajeError();

   
    protected abstract String getUrlRedireccion();
}
