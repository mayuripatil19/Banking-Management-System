package com.mayuri.banking.repository;
import com.mayuri.banking.entity.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface BankAccountRepository extends JpaRepository<BankAccount,Long> {
 Optional<BankAccount> findByAccountNumber(String accountNumber);
}
