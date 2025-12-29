package com.example.obligatorioDDA.Controladores;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.validation.constraints.NotBlank;
import org.springframework.validation.annotation.Validated;

import com.example.obligatorioDDA.DTOs.BonficacionDTO;
import com.example.obligatorioDDA.Dominio.Bonificacion;
import com.example.obligatorioDDA.Mappers.BonificacionMapper;
import com.example.obligatorioDDA.Servicios.Fachada;
import com.example.obligatorioDDA.Utiles.Respuesta;
import com.example.obligatorioDDA.excepciones.SistemaPeajesException;


@RestController
@RequestMapping("/bonificacion")
@Validated
public class BonificacionController {
    private final Fachada fachada = Fachada.getInstancia();

    @GetMapping("/")
    public List<Respuesta> listarBonificaciones() throws SistemaPeajesException {
        List<Bonificacion> bonificaciones = fachada.obtenerTodasLasBonificaciones();
        List<BonficacionDTO> bonificacionesDto = BonificacionMapper.bonificacionesToDTO(bonificaciones);
        return Respuesta.lista(new Respuesta("Bonificaciones", bonificacionesDto));

    }
    @GetMapping("/obtenerPorNombre")
    public List<Respuesta> getBonificacionPorNombre(
            @RequestParam @NotBlank(message = "El nombre de la bonificación no puede estar vacío") String nombre) throws SistemaPeajesException {
        Bonificacion bonificacion = fachada.obtenerBonificacionPorNombre(nombre);
        BonficacionDTO bonificacionDto = BonificacionMapper.bonificacionToDTO(bonificacion);
        return Respuesta.lista(new Respuesta("Bonificación encontrada", bonificacionDto));
       
    }   
    

}
