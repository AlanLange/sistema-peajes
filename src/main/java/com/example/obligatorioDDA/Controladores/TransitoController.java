package com.example.obligatorioDDA.Controladores;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.obligatorioDDA.DTOs.ResultadoTransitoDTO;
import com.example.obligatorioDDA.Dominio.Bonificacion;
import com.example.obligatorioDDA.Dominio.Propietario;
import com.example.obligatorioDDA.Dominio.Puesto;
import com.example.obligatorioDDA.Dominio.Tarifa;
import com.example.obligatorioDDA.Dominio.Transito;
import com.example.obligatorioDDA.Dominio.Vehiculo;
import com.example.obligatorioDDA.Mappers.TransitoMapper;
import com.example.obligatorioDDA.Servicios.Fachada;
import com.example.obligatorioDDA.Utiles.Respuesta;
import com.example.obligatorioDDA.excepciones.SistemaPeajesException;

import jakarta.servlet.http.HttpSession;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import org.springframework.validation.annotation.Validated;

@RestController
@RequestMapping("/transito")
@Validated
public class TransitoController {

    private final Fachada fachada = Fachada.getInstancia();

    @PostMapping("/emularTransito")
    public List<Respuesta> emularTransito(
            @RequestParam @NotBlank(message = "La matrícula no puede estar vacía") String matricula,
            @RequestParam @Positive(message = "El ID del puesto debe ser positivo") int puestoId,
            @RequestParam @NotBlank(message = "La fecha y hora no pueden estar vacías") String fechaHora,
            HttpSession sesion) throws SistemaPeajesException {
        ValidadorSesion.obtenerAdministrador(sesion);
        LocalDateTime fechaHoraDT = LocalDateTime.parse(fechaHora);
        Vehiculo v = fachada.obtenerVehiculoPorMatricula(matricula);
        Propietario p = fachada.obtenerPropietarioPorVehiculo(v);
        Puesto puesto = fachada.obtenerPuestoPorId(puestoId);
        Bonificacion bonificacion = fachada.obtenerBonificacionParaTransito(p, puesto);
        Tarifa tarifa = puesto.tarifaParaOExcepcion(v.getCategoriaVehiculo());

        Transito nuevoTransito = fachada.EmularTransito(v, puesto, tarifa, p, bonificacion, fechaHoraDT);
        ResultadoTransitoDTO resultado = TransitoMapper.transitoToResultadoDTO(nuevoTransito);
        return Respuesta.lista(new Respuesta("ResultadoEmulacionTransito", resultado));

    }

}
