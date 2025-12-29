package com.example.obligatorioDDA.Controladores;

import com.example.obligatorioDDA.Utiles.Respuesta;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador dedicado para manejar el logout de todos los tipos de usuarios.
 * Detecta el tipo de usuario en sesión y redirige a la página de login correspondiente.
 */
@RestController
@RequestMapping("/auth")
public class LogoutController {

    private static final String S_ADMIN = "usuarioAdmin";
    private static final String S_PROP = "usuarioPropietario";

    @PostMapping("/logout")
    public List<Respuesta> logout(HttpSession sesion) {
        // Detectar tipo de usuario antes de invalidar la sesión
        boolean esAdmin = sesion.getAttribute(S_ADMIN) != null;
        boolean esPropietario = sesion.getAttribute(S_PROP) != null;

        // Invalidar sesión
        sesion.invalidate();

        // Redirigir según el tipo de usuario
        String urlRedirect;
        if (esAdmin) {
            urlRedirect = "loginAdministrador.html";
        } else if (esPropietario) {
            urlRedirect = "loginPropietario.html";
        } else {
            // Por defecto, redirigir al login de propietario si no hay sesión activa
            urlRedirect = "loginPropietario.html";
        }

        return Respuesta.lista(new Respuesta("logoutExitoso", urlRedirect));
    }
}
