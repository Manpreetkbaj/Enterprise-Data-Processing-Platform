package com.portfolio.enterprise.service;
import com.portfolio.enterprise.model.TransactionRecord;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class TransactionValidatorTest {
  private final TransactionValidator v = new TransactionValidator();
  @Test void acceptsValidRecord(){
    var r=new TransactionRecord("T1","C1","P1",new BigDecimal("10.00"),"CAD", LocalDate.now());
    assertTrue(v.validate(r).isEmpty());
  }
  @Test void rejectsNegativeAmount(){
    var r=new TransactionRecord("T1","C1","P1",new BigDecimal("-1"),"CAD", LocalDate.now());
    assertFalse(v.validate(r).isEmpty());
  }
}
