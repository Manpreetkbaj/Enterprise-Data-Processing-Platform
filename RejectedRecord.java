package com.portfolio.enterprise.entity;
import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name="rejected_records")
public class RejectedRecord {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  private String transactionId;
  @Column(length=2000) private String reason;
  private Instant rejectedAt = Instant.now();
  protected RejectedRecord(){}
  public RejectedRecord(String transactionId, String reason){
    this.transactionId=transactionId; this.reason=reason;
  }
}
