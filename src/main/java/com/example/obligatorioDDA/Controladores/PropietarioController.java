package com.example.obligatorioDDA.Controladores;

import com.example.obligatorioDDA.Servicios.Fachada;
import com.example.obligatorioDDA.Dominio.*;
import com.example.obligatorioDDA.Dominio.eventos.Observador;
import com.example.obligatorioDDA.Mappers.AsignacionBonificacionMapper;
import com.example.obligatorioDDA.Mappers.NotificacionMapper;
import com.example.obligatorioDDA.Mappers.PropietarioMapper;
import com.example.obligatorioDDA.Mappers.TransitoMapper;
import com.example.obligatorioDDA.Mappers.VehiculoMapper;
import com.example.obligatorioDDA.DTOs.*;
import com.example.obligatorioDDA.Utiles.ConexionNavegador;
import com.example.obligatorioDDA.Utiles.Respuesta;
import com.example.obligatorioDDA.excepciones.SistemaPeajesException;

import jakarta.servlet.http.HttpSession;

import org.springframework.http.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/propietario")
@Scope("session")
public class PropietarioController implements Observador {

        private static final String S_PROP_CI = "ciPropietario";
        
        private static final Map<String, ConexionNavegador> conexionesPorCI = new ConcurrentHashMap<>();
        private static final Map<String, PropietarioController> observadoresPorCI = new ConcurrentHashMap<>();

        private final Fachada fachada = Fachada.getInstancia();
        private final ConexionNavegador conexionNavegador;

    public PropietarioController(@Autowired ConexionNavegador conexionNavegador) {
        this.conexionNavegador = conexionNavegador;
    }
        @GetMapping("/iniciarVista")
        public List<Respuesta> iniciarVista(HttpSession sesion) throws SistemaPeajesException {
                Propietario p = ValidadorSesion.obtenerPropietario(sesion);
                String ci = p.getCi();
                
                conexionesPorCI.put(ci, conexionNavegador);
                observadoresPorCI.put(ci, this);
                p.agregarObservador(this);

                return construirRespuestaTablero(p);
        }
        
        private List<Respuesta> construirRespuestaTablero(Propietario p) {
                HeaderPropietarioDTO header = PropietarioMapper.propietarioToHeaderPropietarioDTO(p);
                List<BonificacionAsignadaDTO> bonificaciones = AsignacionBonificacionMapper
                                .asignacionesBonificacionToDTO(p.getBonificaciones());
                List<NotificacionDTO> notificaciones = NotificacionMapper.notificacionesToDTO(p.getNotificaciones());
                List<VehiculoResumenDTO> vehiculos = VehiculoMapper.vehiculosToVehiculoResumenDTO(p.getVehiculos());
                List<TransitoDTO> transitos = TransitoMapper.transitosToDTO(p.getTransitos());
                
                TableroPropietarioDTO tablero = new TableroPropietarioDTO(
                                header, bonificaciones, vehiculos, transitos, notificaciones);
                
                return Respuesta.lista(new Respuesta("tableroPropietario", tablero));
        }

        // ====== Borrar notificaciones (Experto) ======
        @PostMapping("/borrarNotificaciones")
        public List<Respuesta> borrarNotificaciones(HttpSession sesion) throws SistemaPeajesException {
                Propietario p = ValidadorSesion.obtenerPropietario(sesion);
                
                List<Notificacion> notifs = p.getNotificaciones();
                if (notifs == null || notifs.isEmpty()) {
                        throw new SistemaPeajesException("No hay notificaciones para borrar");
                }
                fachada.borrarNotificacionesDePropietario(p);

                return iniciarVista(sesion);
        }

        @GetMapping("/buscarPorCi")
        public List<Respuesta> getPropietarioPorCi(@RequestParam String ci, HttpSession sesion)
                        throws SistemaPeajesException {
                ValidadorSesion.obtenerAdministrador(sesion);
                Propietario propietario = fachada.obtenerPropietarioPorCi(ci);
                if (propietario == null) {
                        return Respuesta.lista(new Respuesta("error", "no existe el propietario"));
                }
                PropietarioDTO propietarioDTO = PropietarioMapper.propietarioToPropietarioDTO(propietario);
                return Respuesta.lista(new Respuesta("propietario", propietarioDTO));
        }

        @PostMapping("/cambiarEstado")
        public List<Respuesta> cambiarEstado(@RequestParam String ci, @RequestParam String estado, HttpSession sesion)
                        throws SistemaPeajesException {
                ValidadorSesion.obtenerAdministrador(sesion);
                Propietario propietario = fachada.obtenerPropietarioPorCi(ci);
                
                EstadoPropietario estadoPropietario = fachada.obtenerEstadoPorNombre(estado);
                
                fachada.cambiarEstadoPropietario(ci, estadoPropietario);
                PropietarioDTO propietarioDTO = PropietarioMapper.propietarioToPropietarioDTO(propietario);
                
                return Respuesta.lista(new Respuesta("estadoCambiado", propietarioDTO));
        }

        // Buscar las bonificaciones por propietario
        @GetMapping("/bonificacionesAsignadas")
        public List<Respuesta> getBonificacionesAsignadas(@RequestParam String ci, HttpSession sesion)
                        throws SistemaPeajesException {
                ValidadorSesion.obtenerAdministrador(sesion);
                List<AsignacionBonificacion> asignaciones = fachada
                                .obtenerAsignacionesDeBonificacionesDePropietario(ci);
                List<BonificacionAsignadaDTO> bonificacionesDTO = AsignacionBonificacionMapper
                                .asignacionesBonificacionToDTO(asignaciones);
                return Respuesta.lista(new Respuesta("bonificacionesAsignadas", bonificacionesDTO));

        }

        @PostMapping("/asignarBonificacion")
        public List<Respuesta> asignarBonificacion(@RequestParam String ci, @RequestParam String bonificacion,
                        @RequestParam int puestoId, HttpSession sesion) throws SistemaPeajesException {
                ValidadorSesion.obtenerAdministrador(sesion);
                Bonificacion bonif = fachada.obtenerBonificacionPorNombre(bonificacion);
                Puesto puesto = fachada.obtenerPuestoPorId(puestoId);
                fachada.asignarBonificacionAPropietario(ci, bonif, puesto);
                return Respuesta.lista(new Respuesta("bonificacionAsignada", "Bonificación asignada con éxito"));
        }

        // Endpoint SSE para actualizaciones en tiempo real del tablero
        @GetMapping(value = "/tablero/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
        public SseEmitter streamTablero(HttpSession sesion) throws SistemaPeajesException {
                ValidadorSesion.obtenerPropietario(sesion);
                String ci = (String) sesion.getAttribute(S_PROP_CI);
                
                conexionNavegador.conectarSSE();
                SseEmitter emitter = conexionNavegador.getConexionSSE();
                
                if (emitter == null) {
                        throw new SistemaPeajesException("No se pudo establecer la conexión SSE");
                }
                
                conexionesPorCI.put(ci, conexionNavegador);
                return emitter;
        }

        @Override
        public void actualizar(Object evento, Object origen) {
                if (origen instanceof Propietario) {
                        Propietario propietarioOrigen = (Propietario) origen;
                        ConexionNavegador conexion = conexionesPorCI.get(propietarioOrigen.getCi());
                        
                        if (conexion != null) {
                                List<Respuesta> respuestas = construirRespuestaTablero(propietarioOrigen);
                                conexion.enviarJSON(respuestas);
                        }
                }
        }

       


}


