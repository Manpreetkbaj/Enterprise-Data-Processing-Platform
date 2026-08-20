package com.portfolio.enterprise.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name="transactions", uniqueConstraints=@UniqueConstraint(columnNames="transaction_id"))
public class TransactionEntity {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
  private Long id;
  @Column(name="transaction_id", nullable=false) private String transactionId;
  @Column(name="customer_id", nullable=false) private String customerId;
  @Column(name="product_code", nullable=false) private String productCode;
  @Column(nullable=false) private BigDecimal amount;
  @Column(nullable=false) private String currency;
  @Column(name="transaction_date", nullable=false) private LocalDate transactionDate;
  @Column(name="source_system") private String sourceSystem;

  protected TransactionEntity() {}
  public TransactionEntity(String transactionId, String customerId, String productCode,
                           BigDecimal amount, String currency, LocalDate transactionDate,
                           String sourceSystem) {
    this.transactionId=transactionId; this.customerId=customerId; this.productCode=productCode;
    this.amount=amount; this.currency=currency; this.transactionDate=transactionDate;
    this.sourceSystem=sourceSystem;
  }
  public String getTransactionId(){return transactionId;}
  public String getCustomerId(){return customerId;}
  public String getProductCode(){return productCode;}
  public BigDecimal getAmount(){return amount;}
  public String getCurrency(){return currency;}
  public LocalDate getTransactionDate(){return transactionDate;}
  public String getSourceSystem(){return sourceSystem;}
}
