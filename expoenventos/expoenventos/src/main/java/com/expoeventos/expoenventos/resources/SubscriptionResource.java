package com.expoeventos.expoenventos.resources;


import com.expoeventos.expoenventos.entities.Subscription;
import com.expoeventos.expoenventos.services.SubscriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/subscription")

public class SubscriptionResource {
    @Autowired
    SubscriptionService subscriptionService;

    @GetMapping
    public ResponseEntity<java.util.List<Subscription>> findAllSubscriptions(){
        List<Subscription> listSubscriptions = subscriptionService.findAllSubscription();
        return ResponseEntity.ok().body(listSubscriptions);
    }

}
