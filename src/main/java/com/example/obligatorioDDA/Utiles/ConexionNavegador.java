
package com.example.obligatorioDDA.Utiles;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;


@Component
@Scope("session")
public class ConexionNavegador  {

    private SseEmitter conexionSSE;
    private final ObjectMapper objectMapper;
    
    public ConexionNavegador() {
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
        this.objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    public void conectarSSE() {
        if (conexionSSE != null) {
            cerrarConexion();
        }
        long timeOut = 30 * 60 * 1000;
        conexionSSE = new SseEmitter(timeOut);
        
    }
    public void cerrarConexion(){
        try{
            if(conexionSSE!=null){
                conexionSSE.complete();
                conexionSSE = null;
            }
        }catch(Exception e){}
    }

    public SseEmitter getConexionSSE() {
        return conexionSSE;
    }
     
    public void enviarJSON(Object informacion) {
        try {
            String json = objectMapper.writeValueAsString(informacion);
            enviarMensaje(json);
        } catch (JsonProcessingException e) {
            System.err.println("Error al convertir a JSON: " + e.getMessage());
        }
    }
    public void enviarMensaje(String mensaje) {
        if(conexionSSE == null) {
            return;
        }
        try {
            conexionSSE.send(mensaje);
        } catch (Throwable e) {
            System.err.println("Error al enviar mensaje SSE: " + e.getMessage());
            cerrarConexion();
        }
    }
    
  

}
