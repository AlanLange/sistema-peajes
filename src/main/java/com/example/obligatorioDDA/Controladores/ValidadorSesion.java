package com.example.obligatorioDDA.Controladores;
import com.example.obligatorioDDA.Dominio.Administrador;
import com.example.obligatorioDDA.Dominio.Propietario;
import com.example.obligatorioDDA.excepciones.SistemaPeajesException;

import jakarta.servlet.http.HttpSession;

public final class ValidadorSesion {

    private ValidadorSesion() { }

    // Método base: exige que haya alguien logueado
    private static Object obtenerSesionObligatoria(HttpSession sesion) throws SistemaPeajesException {
        Object obj = sesion.getAttribute("sesion");
        if (obj == null) {
            throw new SistemaPeajesException("Usuario no autenticado");
        }
        return obj;
    }

    public static Propietario obtenerPropietario(HttpSession sesion) throws SistemaPeajesException {
        Object obj = obtenerSesionObligatoria(sesion);
        if (!(obj instanceof Propietario)) {
            throw new SistemaPeajesException("Solo un propietario puede acceder a esta funcionalidad");
        }
        return (Propietario) obj;
    }

    public static Administrador obtenerAdministrador(HttpSession sesion) throws SistemaPeajesException {
        Object obj = obtenerSesionObligatoria(sesion);
        if (!(obj instanceof Administrador)) {
            throw new SistemaPeajesException("Solo un administrador puede realizar esta operación");
        }
        return (Administrador) obj;
    }
}

