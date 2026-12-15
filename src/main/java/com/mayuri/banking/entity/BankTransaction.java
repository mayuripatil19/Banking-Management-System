package com.mayuri.banking.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity
@Table(name="bank_transactions")
public class BankTransaction {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String transactionType;
 @Column(nullable=false, precision=15, scale=2) private BigDecimal amount;
 @Column(nullable=false) private String fromAccount;
 private String toAccount;
 @Column(nullable=false) private LocalDateTime transactionTime=LocalDateTime.now();
 protected BankTransaction(){}
 public BankTransaction(String type, BigDecimal amount, String from, String to){
  this.transactionType=type; this.amount=amount; this.fromAccount=from; this.toAccount=to;
 }
 public Long getId(){return id;} public String getTransactionType(){return transactionType;}
 public BigDecimal getAmount(){return amount;} public String getFromAccount(){return fromAccount;}
 public String getToAccount(){return toAccount;} public LocalDateTime getTransactionTime(){return transactionTime;}
}
