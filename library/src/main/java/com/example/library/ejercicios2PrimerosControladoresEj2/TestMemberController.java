package com.example.library.ejercicios2PrimerosControladoresEj2;

import com.example.library.ejercicios2PrimerosControladoresEj2.model.Member;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class TestMemberController {
    /*
    Crea un record llamado Member (socio) en el paquete model, con estos atributos:

id (Long).

name (String).

email (String).

active (boolean).

Crea una clase TestMemberController con el método GET /test/members, que devuelve una lista con tres socios. Comprueba en el navegador el JSON que se obtiene.
     */
    @GetMapping("/test/members")
    public List<Member> membersList(){
        return List.of(
                new Member(1L, "Sara Rojas Gamez","sara@gmail.com",false),
                new Member(2L, "Santiago Mefle Rafel","santiago@email.com",true),
                new Member(3L, "Eva Macías","eva@gmail.com",true)
        );
    }
}
