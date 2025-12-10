package com.lta.cursoapis.curso_introduccion_apis.controller.pruebas;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/*
    -Controller: Es una clase en Java que gestiona las solicitudes HTYTP como (GET, POST, PUT, DELETE)
    que llega  a la aplicacion Web o API, es el puente entre el cliente y la logica del negocio o servicios
    En otras palabras es lo que defines que hacer cuando ejecutas una URL

    -Controlador REST: Es una clase de Java que expone rutas HTTP(URLs) para que
    otros sistemas puedan enviarle peticiones y recibir respuestas en formato JSON

    -Indica que esta clase es un controlador REST
    -Combina @Controller y @ResponseBody
    -No se trabaja con vistas HTML
*/


@RestController // Indicamos que esta clase es un controlador Web en APIs REST
@RequestMapping("/micontroller") // Configuramos una URL base para todos los metodos del controlador
public class SaludoController {

    @GetMapping("/saludo")
    public String saludar(){
        return "Hola Mundo";
    }

}