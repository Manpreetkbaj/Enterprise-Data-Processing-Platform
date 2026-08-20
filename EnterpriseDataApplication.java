package com.portfolio.enterprise;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;

@SpringBootApplication
@EnableBatchProcessing
public class EnterpriseDataApplication {
  public static void main(String[] args) {
    SpringApplication.run(EnterpriseDataApplication.class, args);
  }
}
