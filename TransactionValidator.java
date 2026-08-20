package com.portfolio.enterprise.service;
import com.portfolio.enterprise.model.TransactionRecord;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.util.*;

@Component
public class TransactionValidator {
  public List<String> validate(TransactionRecord r){
    List<String> errors = new ArrayList<>();
    if(r.transactionId()==null || r.transactionId().isBlank()) errors.add("transactionId missing");
    if(r.customerId()==null || r.customerId().isBlank()) errors.add("customerId missing");
    if(r.amount()==null || r.amount().compareTo(BigDecimal.ZERO)<=0) errors.add("amount must be positive");
    if(r.currency()==null || !Set.of("USD","CAD","EUR","GBP").contains(r.currency().toUpperCase()))
      errors.add("unsupported currency");
    if(r.transactionDate()==null) errors.add("transactionDate missing");
    return errors;
  }
}
