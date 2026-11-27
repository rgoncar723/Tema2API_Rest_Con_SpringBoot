package com.example.library.Ejercicios2PrimerosControladoresEj3;

import com.example.library.Ejercicios2PrimerosControladoresEj3.model.Book;
import com.example.library.Ejercicios2PrimerosControladoresEj3.model.LoanSummary;
import com.example.library.ejercicios2PrimerosControladoresEj2.model.Member;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestLoanController {
    /*
    Un objeto puede contener otros objetos. Crea un record llamado LoanSummary (resumen de préstamo) en el paquete model, con estos atributos:

id (Long).

member (Member).

book (Book).

loanDate (String).

Crea una clase TestLoanController con un método que responda a GET /test/loans y devuelva un préstamo del socio 1 y del libro El Quijote.

Comprueba el resultado en el navegador.


     */
    @GetMapping("/test/loans")
    public LoanSummary loanInfor(){
        return new LoanSummary(1L, new Member(1L, "Sara","sara@email.com",true),new Book(1L, "El Quijote de la Mancha"),"19-11-2026");
    }
}
