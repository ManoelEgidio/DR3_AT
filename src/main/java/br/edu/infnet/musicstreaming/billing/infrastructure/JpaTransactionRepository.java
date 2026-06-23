package br.edu.infnet.musicstreaming.billing.infrastructure;

import br.edu.infnet.musicstreaming.billing.domain.BillingRepositories;
import br.edu.infnet.musicstreaming.billing.domain.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface JpaTransactionRepository
        extends BillingRepositories.Transactions, JpaRepository<Transaction, UUID> {
}
