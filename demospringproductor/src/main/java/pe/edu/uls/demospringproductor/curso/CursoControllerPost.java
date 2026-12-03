package pe.edu.uls.demospringproductor.curso;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import tools.jackson.databind.ObjectMapper;

@RestController
public class CursoControllerPost {

    @Autowired
    JmsTemplate jmsTemplate;

    @PostMapping("/enviar-curso")
    public Map<String, Object> enviarCurso(@RequestBody Map<String, Object> curso) {
        ObjectMapper om = new ObjectMapper();
        String json = om.writeValueAsString(curso);
        
        jmsTemplate.convertAndSend("cola.dyac", json);
        System.out.println(">>> Curso enviado correctamente a MQ: " + json);
        
        return curso;
    }
}