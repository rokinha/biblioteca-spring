package com.holamundo.ejemplo.holamundo.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;



@RestController

public class HolaMundoController {

    @GetMapping("api/vi/hola")
    public String holaMundo()
    {
        return "¡Hola Mundo!";
    }
}
