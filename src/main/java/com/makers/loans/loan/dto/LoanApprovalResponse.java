package com.makers.loans.loan.dto;

public record LoanApprovalResponse(Long loanId, String status) {
    public static LoanApprovalResponse of(Long loanId, String status) {
        return new LoanApprovalResponse(loanId, status);
    }
}
