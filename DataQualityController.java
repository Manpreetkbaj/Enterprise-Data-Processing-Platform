package com.portfolio.enterprise.controller;
import com.portfolio.enterprise.repository.*;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/data-quality")
public class DataQualityController {
  private final TransactionRepository tx;
  private final RejectedRecordRepository rejects;
  public DataQualityController(TransactionRepository tx, RejectedRecordRepository rejects){
    this.tx=tx; this.rejects=rejects;
  }
  @GetMapping("/summary")
  public Map<String,Long> summary(){
    return Map.of("accepted", tx.count(), "rejected", rejects.count());
  }
}
