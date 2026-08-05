package com.makers.loans.loan.dto;

import java.math.BigDecimal;

import com.makers.loans.loan.model.Loan;
import com.makers.loans.loan.model.LoanStatus;

public record LoanResponse(BigDecimal amount, BigDecimal interestRate, LoanStatus status, Integer termMonths) {
    public static LoanResponse fromEntity(Loan loan) {
        return new LoanResponse(
            loan.getAmount(),
            loan.getInterestRate(),
            loan.getStatus(),
            loan.getTermMonths()
        );
    }
}