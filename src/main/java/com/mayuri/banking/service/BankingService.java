package com.mayuri.banking.service;
import com.mayuri.banking.entity.*;
import com.mayuri.banking.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;
@Service
public class BankingService {
 private final BankAccountRepository accounts; private final BankTransactionRepository transactions;
 public BankingService(BankAccountRepository a, BankTransactionRepository t){accounts=a;transactions=t;}
 public BankAccount create(String holder, String number, BigDecimal opening, String type){
  if(holder==null||holder.isBlank()||number==null||number.isBlank()) throw new IllegalArgumentException("Holder name and account number are required");
  if(opening==null||opening.compareTo(BigDecimal.ZERO)<0) throw new IllegalArgumentException("Opening balance cannot be negative");
  if(accounts.findByAccountNumber(number).isPresent()) throw new IllegalArgumentException("Account number already exists");
  return accounts.save(new BankAccount(number,holder,opening,type==null?"SAVINGS":type));
 }
 public List<BankAccount> all(){return accounts.findAll();}
 public BankAccount get(String number){return accounts.findByAccountNumber(number).orElseThrow(()->new IllegalArgumentException("Account not found"));}
 @Transactional
 public BankTransaction deposit(String number, BigDecimal amount){
  validateAmount(amount); BankAccount a=get(number); a.setBalance(a.getBalance().add(amount));
  return transactions.save(new BankTransaction("DEPOSIT",amount,number,null));
 }
 @Transactional
 public BankTransaction withdraw(String number, BigDecimal amount){
  validateAmount(amount); BankAccount a=get(number);
  if(a.getBalance().compareTo(amount)<0) throw new IllegalArgumentException("Insufficient balance");
  a.setBalance(a.getBalance().subtract(amount));
  return transactions.save(new BankTransaction("WITHDRAWAL",amount,number,null));
 }
 @Transactional
 public BankTransaction transfer(String from, String to, BigDecimal amount){
  validateAmount(amount); if(from.equals(to)) throw new IllegalArgumentException("Source and destination accounts must differ");
  BankAccount source=get(from), destination=get(to);
  if(source.getBalance().compareTo(amount)<0) throw new IllegalArgumentException("Insufficient balance");
  source.setBalance(source.getBalance().subtract(amount)); destination.setBalance(destination.getBalance().add(amount));
  return transactions.save(new BankTransaction("TRANSFER",amount,from,to));
 }
 public List<BankTransaction> history(String number){get(number); return transactions.findByFromAccountOrToAccountOrderByTransactionTimeDesc(number,number);}
 private void validateAmount(BigDecimal amount){if(amount==null||amount.compareTo(BigDecimal.ZERO)<=0) throw new IllegalArgumentException("Amount must be greater than zero");}
}
