package com.makers.loans.loan.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.makers.loans.loan.dto.LoanApprovalResponse;
import com.makers.loans.loan.dto.LoanRequest;
import com.makers.loans.loan.dto.LoanResponse;
import com.makers.loans.loan.exception.LoanException;
import com.makers.loans.loan.model.Loan;
import com.makers.loans.loan.model.LoanStatus;
import com.makers.loans.loan.repository.LoanRepository;

@Service
public class LoanService {
    private static final Logger log = LoggerFactory.getLogger(
        LoanService.class
    );

    private final LoanRepository loanRepository;

    public LoanService(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    @Transactional(readOnly = true)
    public List<LoanResponse> getLoans() {
        return loanRepository.findAll().stream()
            .map(LoanResponse::fromEntity)
            .toList();
    }

    @Transactional(readOnly = true)
    public List<LoanResponse> getLoansByUser(Long userId) {
        return loanRepository.findByUserId(userId).stream()
            .map(LoanResponse::fromEntity)
            .toList();
    }

    @Transactional
    public LoanResponse requestLoan(LoanRequest loanRequest) {
        log.info("Requesting loan: {}", loanRequest);

        Loan loan = new Loan();
        loan.setAmount(loanRequest.amount());
        loan.setInterestRate(loanRequest.interestRate());
        loan.setTermMonths(loanRequest.termMonths());
        loan.setStatus(LoanStatus.PENDING);
        loanRepository.save(loan);
        return LoanResponse.fromEntity(loan);
    }

    @Transactional(readOnly = true)
    public LoanResponse getLoanById(Long id) {
        Loan loan = loanRepository.findById(id)
            .orElseThrow(() -> new LoanException("Loan not found"));
        return LoanResponse.fromEntity(loan);
    }

    @Transactional
    public LoanApprovalResponse updateLoanStatus(Long id, LoanStatus status) {
        Loan loan = loanRepository.findById(id)
            .orElseThrow(() -> new LoanException("Loan not found"));
        loan.setStatus(status);
        loanRepository.save(loan);
        return LoanApprovalResponse.of(id, status.name());
    }
}
