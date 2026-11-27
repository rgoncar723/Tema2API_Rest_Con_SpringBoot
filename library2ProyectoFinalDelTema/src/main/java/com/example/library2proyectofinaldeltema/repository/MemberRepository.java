package com.example.library2proyectofinaldeltema.repository;

import com.example.library2proyectofinaldeltema.model.Member;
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
    private final AtomicLong idGenerator = new AtomicLong();

    public List<Member> findAll() {
        return memberMap.values().stream()
                .sorted(Comparator.comparing(Member::id))
                .toList();
    }

    public Optional<Member> findById(Long id) {
        return Optional.ofNullable(memberMap.get(id));
    }

    public boolean existsById(Long id) {
        return memberMap.containsKey(id);
    }
    public void deleteById(Long id){
        memberMap.remove(id);
    }
    public boolean isEmailDuplicated(String email){
        return memberMap.values().stream().anyMatch(m -> m.email().equalsIgnoreCase(email));
    }
    public Member save(Member member) {
        Long id = member.id() != null ? member.id() : idGenerator.incrementAndGet();
        Member saved = new Member(id, member.name(), member.email(), member.active());
        memberMap.put(id, saved);
        return saved;
    }
    public int getCount(){
        return memberMap.size();
    }

}
