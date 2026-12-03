package pe.edu.uls.demospringproductor.curso;

import java.util.Map;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

import tools.jackson.databind.ObjectMapper;

@Component
public class CursoComponentConsumidor {

    //@JmsListener(destination = "cola.dyac")
    public void recibirCurso(String mensaje) {
        System.out.println("Mensaje de curso recibido: " + mensaje);
        
        ObjectMapper om = new ObjectMapper();
        Map<String, Object> map = om.readValue(mensaje, Map.class);
        
        System.out.println("Recibido: "+map);

    }
}