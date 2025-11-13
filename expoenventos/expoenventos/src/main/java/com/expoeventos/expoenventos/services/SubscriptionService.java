package com.expoeventos.expoenventos.services;

import com.expoeventos.expoenventos.entities.Subscription;
import com.expoeventos.expoenventos.repositories.SubscriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubscriptionService {
    @Autowired
    private SubscriptionRepository subscriptionRepository;

    public List<Subscription> findAllSubscription(){
        return subscriptionRepository.findAll();
    }
}
