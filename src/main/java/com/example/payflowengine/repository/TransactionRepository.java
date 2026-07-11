package com.example.payflowengine.repository;
import com.example.payflowengine.entity.Transaction;
import org.springframework.data.domain.Limit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
@Repository
public interface TransactionRepository extends JpaRepository<Transaction,Long>{
    Optional<Transaction> findByIdempotencyKey(String idempotencyKey);
}
