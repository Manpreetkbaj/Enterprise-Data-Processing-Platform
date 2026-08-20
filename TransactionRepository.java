package com.portfolio.enterprise.repository;
import com.portfolio.enterprise.entity.TransactionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
public interface TransactionRepository extends JpaRepository<TransactionEntity,Long>{
  boolean existsByTransactionId(String transactionId);
}
