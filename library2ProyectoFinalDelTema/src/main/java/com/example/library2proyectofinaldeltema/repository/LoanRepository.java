package com.example.library2proyectofinaldeltema.repository;

import com.example.library2proyectofinaldeltema.model.Loan;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class LoanRepository {
    private final Map<Long, Loan> loanMap = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong();

    public List<Loan> findAll() {
        return loanMap.values().stream()
                .sorted(Comparator.comparing(Loan::id))
                .toList();
    }

    public Optional<Loan> findById(Long id) {
        return Optional.ofNullable(loanMap.get(id));
    }

    public boolean existsById(Long id) {
        return loanMap.containsKey(id);
    }
    public boolean existsActiveLoanByBookId(Long bookId){
        List<Loan> result = loanMap.values().stream().filter(
                l -> l.returnDate() == null && bookId.equals(l.bookId())
        ).toList();
        return !result.isEmpty();
    }

    public void deleteById(Long id) {
        loanMap.remove(id);
    }
    public Loan save(Loan loan) {
        Long id = loan.id() != null ? loan.id() : idGenerator.incrementAndGet();
        Loan saved = new Loan(id, loan.memberId(), loan.bookId(), loan.loanDate(), loan.returnDate());
        loanMap.put(id, saved);
        return saved;

    }
}
