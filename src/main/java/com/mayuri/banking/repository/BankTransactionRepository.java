package com.mayuri.banking.repository;
import com.mayuri.banking.entity.BankTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface BankTransactionRepository extends JpaRepository<BankTransaction,Long> {
 List<BankTransaction> findByFromAccountOrToAccountOrderByTransactionTimeDesc(String from, String to);
}
