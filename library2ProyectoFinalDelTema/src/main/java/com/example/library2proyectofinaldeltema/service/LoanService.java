package com.example.library2proyectofinaldeltema.service;

import com.example.library2proyectofinaldeltema.dto.LoanRequest;
import com.example.library2proyectofinaldeltema.exception.*;
import com.example.library2proyectofinaldeltema.model.Book;
import com.example.library2proyectofinaldeltema.model.Loan;
import com.example.library2proyectofinaldeltema.model.Member;
import com.example.library2proyectofinaldeltema.repository.BookRepository;
import com.example.library2proyectofinaldeltema.repository.LoanRepository;
import com.example.library2proyectofinaldeltema.repository.MemberRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class LoanService {
    private final LoanRepository loanRepository;
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;

    public LoanService(LoanRepository loanRepository, BookRepository bookRepository, MemberRepository memberRepository) {
        this.loanRepository = loanRepository;
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
    }

    public List<Loan> findAll(Long memberId) {
        return loanRepository.findAll();
    }

    public Loan findById(Long id) {
        return loanRepository.findById(id)
                .orElseThrow(() -> new LoanNotFoundException(id));
    }

    public Loan returnLoan(Long id){
        Loan loan = loanRepository.findById(id).orElseThrow(() -> new LoanNotFoundException(id));
        if (loan.returnDate() != null){
            throw new LoanAlreadyReturnedException(id);
        }
        return loanRepository.save(new Loan(id, loan.memberId(), loan.bookId(), loan.loanDate(), LocalDate.now()));
    }

    public Loan create(LoanRequest request) {
        Member member = memberRepository.findById(request.memberId()).orElseThrow(() -> new MemberNotFoundException(request.memberId()));
        if (!member.active()){
            throw new MemberNotActiveException(request.memberId());
        }
        Book book = bookRepository.findById(request.bookId()).orElseThrow(() -> new BookNotFoundException(request.bookId()));
        if (loanRepository.existsActiveLoanByBookId(request.bookId())){
            throw new BookAlreadyLoanException(request.bookId());
        }
        return loanRepository.save(new Loan (null, request.memberId(), request.bookId(), LocalDate.now(), null));

    }

    public Loan update(Long id, LoanRequest request) {
        if (!loanRepository.existsById(id)) {
            throw new LoanNotFoundException(id);
        }
        return loanRepository.save(new Loan (id, request.memberId(), request.bookId(), LocalDate.now(),null));

    }

    public void delete(Long id) {
        if (!loanRepository.existsById(id)) {
            throw new LoanNotFoundException(id);
        }
        loanRepository.deleteById(id);

    }

}
