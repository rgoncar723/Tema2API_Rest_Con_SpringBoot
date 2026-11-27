package com.example.library2validacionyerrores.repository;

import com.example.library2validacionyerrores.model.Member;
import org.springframework.stereotype.Repository;


import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;


@Repository
public class MemberRepository {
    private final Map<Long, Member> memberMap = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public List<Member> findAll(){
        return memberMap
                .values()
                .stream()
                .sorted(Comparator.comparing(Member::name))
                .toList();
    }
    public Optional<Member> findById(Long id){
        return Optional.ofNullable(memberMap.get(id));
    }
    public Optional<Member> findByName(String name){

        return Optional.ofNullable(memberMap.get(name));
    }
    public Optional<Member> findByEmail(String email){

        return Optional.ofNullable(memberMap.get(email));
    }
    public boolean existsByEmailIgnoreCase(String email) {
        if (email == null) {
            return false;
        }
        return memberMap.values().stream()
                .anyMatch(member -> member.email() != null
                        && member.email().equalsIgnoreCase(email));
    }
   public Member save(Member member){
        Long id = member.id() != null ? member.id() : idGenerator.incrementAndGet();
        Member saved = new Member(id, member.name(), member.email(), member.active());
        memberMap.put(id,saved);
       return saved;
   }
   public void deleteById (Long id){
        memberMap.remove(id);
   }
   public int getCount(){
        return memberMap.size();
   }
    public boolean isEmailDuplicated(String email){
        return memberMap
                .values()
                .stream()
                .anyMatch( m -> m.email().equalsIgnoreCase(email));
    }
    public boolean existsById(Long id){
        return memberMap.containsKey(id);
    }
}
