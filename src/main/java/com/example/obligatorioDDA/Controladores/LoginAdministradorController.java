package com.example.obligatorioDDA.Controladores;

import com.example.obligatorioDDA.Dominio.Administrador;
import com.example.obligatorioDDA.Utiles.Respuesta;
import com.example.obligatorioDDA.excepciones.SistemaPeajesException;

import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.validation.annotation.Validated;
import jakarta.validation.constraints.NotBlank;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/auth")
@Validated
public class LoginAdministradorController extends LoginControllerAbstracto<Administrador> {

    private static final String S_ADMIN = "usuarioAdmin";

    @Override
    protected boolean verificarSesionExistente(HttpSession sesion) {
        return sesion.getAttribute(S_ADMIN) != null;
    }

    @Override
    protected Administrador autenticar(String ci, String contrasenia) {
        return fachada.LoginAdministrador(ci, contrasenia);
    }

    @Override
    protected void guardarEnSesion(HttpSession sesion, Administrador admin) {
        sesion.setAttribute(S_ADMIN, admin);
    }

    @Override
    protected String getMensajeError() {
        return "Credenciales incorrectas";
    }

    @Override
    protected String getUrlRedireccion() {
        return "emularTransito.html";
    }

    @PostMapping("/loginAdministrador")
    public List<Respuesta> loginAdministrador(
            HttpSession sesion,
            @RequestParam @NotBlank(message = "La cédula no puede estar vacía") String ci,
            @RequestParam @NotBlank(message = "La contraseña no puede estar vacía") String contrasenia) 
            throws SistemaPeajesException {
        return procesarLogin(sesion, ci, contrasenia);
    }
}
