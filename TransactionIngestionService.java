package com.portfolio.enterprise.service;
import com.portfolio.enterprise.entity.*;
import com.portfolio.enterprise.model.TransactionRecord;
import com.portfolio.enterprise.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class TransactionIngestionService {
  private final TransactionRepository txRepo;
  private final RejectedRecordRepository rejectRepo;
  private final TransactionValidator validator;
  private final TransactionTransformer transformer;

  public TransactionIngestionService(TransactionRepository txRepo, RejectedRecordRepository rejectRepo,
      TransactionValidator validator, TransactionTransformer transformer){
    this.txRepo=txRepo; this.rejectRepo=rejectRepo; this.validator=validator; this.transformer=transformer;
  }

  @Transactional
  public boolean ingest(TransactionRecord raw, String source){
    List<String> errors=validator.validate(raw);
    if(!errors.isEmpty()){
      rejectRepo.save(new RejectedRecord(raw.transactionId(), String.join("; ", errors)));
      return false;
    }
    TransactionRecord r=transformer.normalize(raw);
    if(txRepo.existsByTransactionId(r.transactionId())) return true;
    txRepo.save(new TransactionEntity(r.transactionId(), r.customerId(), r.productCode(),
      r.amount(), r.currency(), r.transactionDate(), source));
    return true;
  }
}
