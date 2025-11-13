package com.expoeventos.expoenventos.repositories;

import com.expoeventos.expoenventos.entities.Subscription;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {
}
