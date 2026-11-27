package com.example.library2validacionyerrores.service;

import com.example.library2validacionyerrores.exception.MemberNotFoundException;
import com.example.library2validacionyerrores.model.Member;
import com.example.library2validacionyerrores.dto.MemberRequest;
import com.example.library2validacionyerrores.exception.DuplicateEmailException;
import com.example.library2validacionyerrores.repository.MemberRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MemberService {
    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public Optional<Member> findByEmail(String email) {
        return memberRepository.findByEmail(email);
    }
    public List<Member> findAll(){
        return memberRepository.findAll();
    }

    public Member create(MemberRequest request) {
        String normalizedEmail = request.email() != null ? request.email().trim() : null;

        if (normalizedEmail != null && memberRepository.existsByEmailIgnoreCase(normalizedEmail)) {
            throw new DuplicateEmailException(normalizedEmail);
        }
        Member member = new Member(null, request.name(), request.email(), request.active());
        return memberRepository.save(member);
    }
    public Member findById(Long id)
    {
        return memberRepository.findById(id).orElseThrow(() -> new MemberNotFoundException(id));
    }
    public Member update(Long id, MemberRequest request){
        if(!memberRepository.existsById(id)){
            throw  new MemberNotFoundException(id);
        }
        if (memberRepository.isEmailDuplicated(request.email())){
            throw  new DuplicateEmailException(request.email());
        }
        Member updatedMember = new Member(id, request.name(), request.email(),request.active());
        return memberRepository.save(updatedMember);
    }
    public void delete(Long id){
        if(memberRepository.existsById(id)){
            memberRepository.deleteById(id);
        }else{
            throw new MemberNotFoundException(id);
        }
    }
    public int getCount(){
        return  memberRepository.getCount();
    }
}