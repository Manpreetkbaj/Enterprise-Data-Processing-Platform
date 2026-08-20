package com.portfolio.enterprise.model;
import java.math.BigDecimal;
import java.time.LocalDate;

public record TransactionRecord(
    String transactionId,
    String customerId,
    String productCode,
    BigDecimal amount,
    String currency,
    LocalDate transactionDate
) {}
