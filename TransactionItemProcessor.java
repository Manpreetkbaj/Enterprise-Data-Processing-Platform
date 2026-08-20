package com.portfolio.enterprise.batch;
import com.portfolio.enterprise.model.TransactionRecord;
import com.portfolio.enterprise.service.TransactionValidator;
import com.portfolio.enterprise.service.TransactionTransformer;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

@Component
public class TransactionItemProcessor implements ItemProcessor<TransactionRecord, TransactionRecord> {
  private final TransactionValidator validator;
  private final TransactionTransformer transformer;
  public TransactionItemProcessor(TransactionValidator validator, TransactionTransformer transformer){
    this.validator=validator; this.transformer=transformer;
  }
  @Override
  public TransactionRecord process(TransactionRecord item){
    return validator.validate(item).isEmpty() ? transformer.normalize(item) : null;
  }
}
