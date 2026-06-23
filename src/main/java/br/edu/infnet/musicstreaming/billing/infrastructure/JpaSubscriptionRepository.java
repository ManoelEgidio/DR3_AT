package br.edu.infnet.musicstreaming.billing.infrastructure;

import br.edu.infnet.musicstreaming.billing.domain.BillingRepositories;
import br.edu.infnet.musicstreaming.billing.domain.Subscription;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface JpaSubscriptionRepository
        extends BillingRepositories.Subscriptions, JpaRepository<Subscription, UUID> {
}
