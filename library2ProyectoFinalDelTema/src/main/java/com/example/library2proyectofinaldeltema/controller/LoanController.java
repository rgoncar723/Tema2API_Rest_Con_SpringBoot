package com.example.library2proyectofinaldeltema.controller;


import com.example.library2proyectofinaldeltema.dto.LoanRequest;
import com.example.library2proyectofinaldeltema.model.Loan;
import com.example.library2proyectofinaldeltema.service.LoanService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/loans")
public class LoanController {
    private final LoanService loanService;

    public LoanController(LoanService loanService){
        this.loanService = loanService;
    }

    @GetMapping
    public List<Loan> getLoans(@RequestParam(required = false) Long memberId){
        return loanService.findAll(memberId);
    }

    @GetMapping("/{id}")
    public Loan getLoan(@PathVariable(required = false) Long id){
        return loanService.findById(id);
    }

    @PostMapping
    public ResponseEntity<Loan> create(@Valid @RequestBody LoanRequest request){
        Loan created = loanService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }
    @PostMapping("{id}/return")
    public Loan returnLoan(@PathVariable Long id){
        return loanService.returnLoan(id);
    }
}

