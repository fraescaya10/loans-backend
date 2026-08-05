package com.makers.loans.loan.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.makers.loans.loan.dto.LoanApprovalResponse;
import com.makers.loans.loan.dto.LoanRequest;
import com.makers.loans.loan.dto.LoanResponse;
import com.makers.loans.loan.model.LoanStatus;
import com.makers.loans.loan.service.LoanService;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @GetMapping
    public ResponseEntity<List<LoanResponse>> getLoans() {
        return ResponseEntity.ok(loanService.getLoans());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<LoanResponse>> getLoansByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(loanService.getLoansByUser(userId));
    }

    @PostMapping
    public ResponseEntity<LoanResponse> requestLoan(@RequestBody LoanRequest loanRequest) {
        return ResponseEntity.ok(loanService.requestLoan(loanRequest));
    }

    @PostMapping("/approve/{loanId}/status/{status}")
    public ResponseEntity<LoanApprovalResponse> updateLoanStatus(@PathVariable Long loanId, @PathVariable LoanStatus status) {
        return ResponseEntity.ok(loanService.updateLoanStatus(loanId, status));
    }
}
