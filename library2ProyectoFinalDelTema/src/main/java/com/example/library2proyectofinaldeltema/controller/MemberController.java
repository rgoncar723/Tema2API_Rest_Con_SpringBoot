package com.example.library2proyectofinaldeltema.controller;


import com.example.library2proyectofinaldeltema.dto.MemberRequest;
import com.example.library2proyectofinaldeltema.model.Member;
import com.example.library2proyectofinaldeltema.service.MemberService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @GetMapping
    public List<Member> findAll() {
        return memberService.findAll();
    }

    @GetMapping("/{id}")
    public Member findById(@PathVariable Long id) {
        return memberService.findById(id);
    }

    @GetMapping("/count")
    public int getCount() {
        return memberService.getCount();
    }

    @PostMapping
    public ResponseEntity<Member> create(@Valid @RequestBody MemberRequest request) {
        Member created = memberService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();
        return ResponseEntity.created(location).body(created);

    }

    @PutMapping("/{id}")
    public Member update(@PathVariable Long id, @Valid @RequestBody MemberRequest request) {
        return memberService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        memberService.delete(id);
    }

    @GetMapping("/create")
    public void createMember(String name, String email, Boolean active){
        create(new MemberRequest(name,email,active));
    }
}
