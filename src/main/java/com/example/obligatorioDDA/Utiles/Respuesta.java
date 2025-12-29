package com.example.obligatorioDDA.Utiles;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Respuesta {

    private String id;
    private Object parametro;

    public Respuesta() {
    }

    public Respuesta(String id, Object parametro) {
        this.id = id;
        this.parametro = parametro;
    }

    public static List<Respuesta> lista(Respuesta respuestas) {
        List<Respuesta> lista = new ArrayList<>();
        lista.add(respuestas);
        return lista;
    }
}
