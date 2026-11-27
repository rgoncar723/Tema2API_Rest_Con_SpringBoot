package com.example.library2proyectofinaldeltema.service;

import com.example.library2proyectofinaldeltema.dto.MemberRequest;
import com.example.library2proyectofinaldeltema.exception.DuplicateEmailException;
import com.example.library2proyectofinaldeltema.exception.MemberNotFoundException;
import com.example.library2proyectofinaldeltema.model.Member;
import com.example.library2proyectofinaldeltema.repository.MemberRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MemberService {
    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public List<Member> findAll() {

        return memberRepository.findAll();
    }

    public Member findById(Long id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new MemberNotFoundException(id));
    }

    public Member create(MemberRequest request) {
        if (memberRepository.isEmailDuplicated(request.email())){
            throw new DuplicateEmailException(request.email());
        }
        Member member = new Member(null, request.name(), request.email(), request.active());
        return memberRepository.save(member);
    }

    public Member update(Long id, MemberRequest request) {
        Optional<Member> aux =  memberRepository.findById(id);
        String auxEmail = "";
        if (aux.isEmpty()) {
            throw new MemberNotFoundException(id);
        } else {
            auxEmail = aux.get().email();
        }

        if (memberRepository.isEmailDuplicated(request.email()) && !auxEmail.equalsIgnoreCase(request.email())){
            throw new DuplicateEmailException(request.email());
        }
        Member member = new Member(id, request.name(), request.email(), request.active());
        return memberRepository.save(member);
    }

    public void delete(Long id) {
        if (!memberRepository.existsById(id)) {
            throw new MemberNotFoundException(id);
        }
        memberRepository.deleteById(id);
    }

    public int getCount(){
        return memberRepository.getCount();
    }

}
