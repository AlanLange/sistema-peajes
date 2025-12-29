package com.example.obligatorioDDA.Controladores;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.obligatorioDDA.DTOs.EstadoPropietarioDTO;
import com.example.obligatorioDDA.Dominio.EstadoPropietario;
import com.example.obligatorioDDA.Mappers.EstadoPropietarioMapper;
import com.example.obligatorioDDA.Servicios.Fachada;
import com.example.obligatorioDDA.Utiles.Respuesta;
import com.example.obligatorioDDA.excepciones.SistemaPeajesException;

import jakarta.servlet.http.HttpSession;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/estado")
public class EstadoController {
    private final Fachada fachada = Fachada.getInstancia();

    
@GetMapping("/")
public List<Respuesta> listarEstados(HttpSession sesion) throws SistemaPeajesException {
ValidadorSesion.obtenerAdministrador(sesion);
List<EstadoPropietario> estados = fachada.getListaEstados();
List<EstadoPropietarioDTO> estadosDto = EstadoPropietarioMapper.toDTO(estados);
return Respuesta.lista(new Respuesta("Estados", estadosDto));
}   

    
}
