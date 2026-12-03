package com.basespringboot.controller;

import com.basespringboot.dto.LoansRequest;
import com.basespringboot.dto.LoansResponse;
import com.basespringboot.service.LoansService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/loans")
@RequiredArgsConstructor
public class LoansController {

    private final LoansService loansService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LoansResponse createLoan(@Valid @RequestBody LoansRequest loansRequest) {
        return loansService.createLoan(loansRequest);
    }

    @GetMapping("/{id}")
    public LoansResponse getLoanById(@PathVariable Long id) {
        return loansService.getLoanById(id);
    }

    @GetMapping
    public List<LoansResponse> getAllLoans() {
        return loansService.getAllLoans();
    }

    @GetMapping("/member/{memberId}")
    public List<LoansResponse> getLoansByMember(@PathVariable Long memberId) {
        return loansService.getLoansByMember(memberId);
    }

    @GetMapping("/book/{bookId}")
    public List<LoansResponse> getLoansByBook(@PathVariable Long bookId) {
        return loansService.getLoansByBook(bookId);
    }

    @PutMapping("/{id}")
    public LoansResponse updateLoan(@PathVariable Long id, @Valid @RequestBody LoansRequest loansRequest) {
        return loansService.updateLoan(id, loansRequest);
    }

    @PatchMapping("/{id}/return")
    public LoansResponse returnLoan(@PathVariable Long id) {
        return loansService.returnLoan(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteLoan(@PathVariable Long id) {
        loansService.deleteLoan(id);
    }
}