package com.example.obligatorioDDA.Controladores;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.obligatorioDDA.DTOs.PuestoDTO;
import com.example.obligatorioDDA.DTOs.TarifaDTO;
import com.example.obligatorioDDA.Dominio.Puesto;
import com.example.obligatorioDDA.Dominio.Tarifa;
import com.example.obligatorioDDA.Mappers.PuestoMapper;
import com.example.obligatorioDDA.Mappers.TarifaMapper;
import com.example.obligatorioDDA.Servicios.Fachada;
import com.example.obligatorioDDA.Utiles.Respuesta;
import com.example.obligatorioDDA.excepciones.SistemaPeajesException;

import jakarta.servlet.http.HttpSession;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.validation.constraints.Positive;
import org.springframework.validation.annotation.Validated;


@RestController
@RequestMapping("/puesto")
@Validated
public class PuestoController {
    private final Fachada fachada = Fachada.getInstancia();

    @GetMapping("/")
    public List<Respuesta> obtenerPuestos(HttpSession sesion) throws SistemaPeajesException{
        ValidadorSesion.obtenerAdministrador(sesion);
        List<Puesto> puestos = fachada.obtenerTodosLosPuestos();
        List<PuestoDTO> puestosDto = PuestoMapper.toDTO(puestos);
        return Respuesta.lista(new Respuesta("Puestos", puestosDto));
    }
    @GetMapping("/tarifas")
    public List<Respuesta> obtenerTarifas(
            @RequestParam @Positive(message = "El ID del puesto debe ser positivo") int puestoId, 
            HttpSession sesion) throws SistemaPeajesException{
        ValidadorSesion.obtenerAdministrador(sesion);
        List<Tarifa> tarifas = fachada.obtenerTarifasPorPuesto(puestoId);
        List<TarifaDTO> tarifasDto = TarifaMapper.tarifasToDTO(tarifas);
        return Respuesta.lista(new Respuesta("Tarifas", tarifasDto));
    
    }
    
    

}
