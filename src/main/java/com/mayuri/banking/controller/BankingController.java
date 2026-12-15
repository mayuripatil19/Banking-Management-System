package com.mayuri.banking.controller;
import com.mayuri.banking.entity.*;
import com.mayuri.banking.service.BankingService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;
@RestController
@RequestMapping("/api")
public class BankingController {
 private final BankingService service;
 public BankingController(BankingService service){this.service=service;}
 public record CreateAccountRequest(@NotBlank String accountHolderName,@NotBlank String accountNumber,@NotNull @DecimalMin("0.00") BigDecimal openingBalance,String accountType){}
 public record AmountRequest(@NotNull @DecimalMin("0.01") BigDecimal amount){}
 public record TransferRequest(@NotBlank String fromAccount,@NotBlank String toAccount,@NotNull @DecimalMin("0.01") BigDecimal amount){}
 @PostMapping("/accounts") public BankAccount create(@Valid @RequestBody CreateAccountRequest r){return service.create(r.accountHolderName(),r.accountNumber(),r.openingBalance(),r.accountType());}
 @GetMapping("/accounts") public List<BankAccount> all(){return service.all();}
 @GetMapping("/accounts/{number}") public BankAccount get(@PathVariable String number){return service.get(number);}
 @PostMapping("/accounts/{number}/deposit") public BankTransaction deposit(@PathVariable String number,@Valid @RequestBody AmountRequest r){return service.deposit(number,r.amount());}
 @PostMapping("/accounts/{number}/withdraw") public BankTransaction withdraw(@PathVariable String number,@Valid @RequestBody AmountRequest r){return service.withdraw(number,r.amount());}
 @PostMapping("/transfers") public BankTransaction transfer(@Valid @RequestBody TransferRequest r){return service.transfer(r.fromAccount(),r.toAccount(),r.amount());}
 @GetMapping("/accounts/{number}/transactions") public List<BankTransaction> history(@PathVariable String number){return service.history(number);}
}
