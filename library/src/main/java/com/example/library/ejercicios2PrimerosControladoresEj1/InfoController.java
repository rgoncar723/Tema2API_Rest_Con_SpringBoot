package com.example.library.ejercicios2PrimerosControladoresEj1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/api/books")
public class InfoController {
        /*
        Crea una clase InfoController en el paquete controller con un método que responda a las peticiones GET /api/info y devuelva el texto Biblioteca del IES Saladillo.

    Arranca la aplicación y comprueba el resultado abriendo http://localhost:8080/api/info en el navegador.
         */
        @GetMapping
        public String library(){
            return "Biblioteca del IES Saladillo";
        }

    }


