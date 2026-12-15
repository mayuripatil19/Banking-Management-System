package com.mayuri.banking.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity
@Table(name="bank_accounts")
public class BankAccount {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false, unique=true, length=20) private String accountNumber;
 @Column(nullable=false) private String accountHolderName;
 @Column(nullable=false, precision=15, scale=2) private BigDecimal balance;
 @Column(nullable=false) private String accountType;
 private LocalDateTime createdAt = LocalDateTime.now();
 protected BankAccount() {}
 public BankAccount(String accountNumber, String accountHolderName, BigDecimal balance, String accountType) {
  this.accountNumber=accountNumber; this.accountHolderName=accountHolderName; this.balance=balance; this.accountType=accountType;
 }
 public Long getId(){return id;} public String getAccountNumber(){return accountNumber;}
 public String getAccountHolderName(){return accountHolderName;} public BigDecimal getBalance(){return balance;}
 public String getAccountType(){return accountType;} public LocalDateTime getCreatedAt(){return createdAt;}
 public void setBalance(BigDecimal balance){this.balance=balance;}
}
