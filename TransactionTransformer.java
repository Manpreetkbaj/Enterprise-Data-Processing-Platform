package com.portfolio.enterprise.service;
import com.portfolio.enterprise.model.TransactionRecord;
import org.springframework.stereotype.Component;
import java.math.RoundingMode;

@Component
public class TransactionTransformer {
  public TransactionRecord normalize(TransactionRecord r){
    return new TransactionRecord(
      r.transactionId().trim(),
      r.customerId().trim().toUpperCase(),
      r.productCode().trim().toUpperCase(),
      r.amount().setScale(2, RoundingMode.HALF_UP),
      r.currency().trim().toUpperCase(),
      r.transactionDate()
    );
  }
}
