package com.portfolio.enterprise.messaging;
import com.portfolio.enterprise.model.TransactionRecord;
import com.portfolio.enterprise.service.TransactionIngestionService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class StreamingTransactionConsumer {
  private final TransactionIngestionService service;
  public StreamingTransactionConsumer(TransactionIngestionService service){this.service=service;}
  @KafkaListener(topics="${app.kafka.topic}")
  public void consume(TransactionRecord record){ service.ingest(record, "KAFKA"); }
}
