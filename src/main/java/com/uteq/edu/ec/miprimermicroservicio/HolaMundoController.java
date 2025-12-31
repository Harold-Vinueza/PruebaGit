package com.uteq.edu.ec.miprimermicroservicio;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HolaMundoController {

    @GetMapping("/hola")
    public String decirHola() {
        return "¡Hola! Este es mi primer microservicio con Spring Boot.";
    }
}
