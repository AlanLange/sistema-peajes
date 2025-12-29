package com.example.obligatorioDDA.Servicios;
import com.example.obligatorioDDA.DatosDePrueba;
import com.example.obligatorioDDA.Dominio.Administrador;
import com.example.obligatorioDDA.Dominio.Propietario;
import com.example.obligatorioDDA.Dominio.Usuario;
import java.util.List;

public class ServicioUsuarios {
    private static final ServicioUsuarios instancia = new ServicioUsuarios();
    private List<Usuario> usuarios;

    private ServicioUsuarios() {
        usuarios = DatosDePrueba.cargarUsuarios();
    }

    public static ServicioUsuarios getInstancia() {
        return instancia;
    }

   private Usuario Login(String ci, String contrasenia) {

        for(Usuario u : usuarios){
            if(u.getCi().equals(ci) && u.autenticar(contrasenia)){
                return u;
            }
        }

        return null;
    }

public Propietario LoginPropietario(String ci, String contrasenia) {
    Usuario u = Login(ci, contrasenia);
    if (u != null && u instanceof Propietario) {
        if(((Propietario) u).puedeIngresar()){
        return (Propietario) u;
        }
    }
    return null;
}

public Administrador LoginAdministrador(String ci, String contrasenia) {
    Usuario u = Login(ci, contrasenia);
    if (u != null && u instanceof Administrador) {
        return (Administrador) u;
    }
    return null;
}

}