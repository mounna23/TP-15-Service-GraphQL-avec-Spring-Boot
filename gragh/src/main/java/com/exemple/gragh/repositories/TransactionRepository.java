package com.exemple.gragh.repositories;

import com.exemple.gragh.entities.Compte;
import com.exemple.gragh.entities.Transaction;
import com.exemple.gragh.entities.TypeTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByCompte(Compte compte);

    @Query("select coalesce(sum(t.montant), 0) from Transaction t where t.type = ?1")
    double sumByType(TypeTransaction type);
}