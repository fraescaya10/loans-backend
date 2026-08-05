package com.makers.loans.loan.dto;

import java.math.BigDecimal;

public record LoanRequest(BigDecimal amount, BigDecimal interestRate, int termMonths) {}
