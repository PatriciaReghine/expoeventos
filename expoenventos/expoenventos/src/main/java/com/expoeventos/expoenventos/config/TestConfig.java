package com.expoeventos.expoenventos.config;

import com.expoeventos.expoenventos.entities.Conference;
import com.expoeventos.expoenventos.entities.Session;
import com.expoeventos.expoenventos.entities.Subscription;
import com.expoeventos.expoenventos.entities.User;
import com.expoeventos.expoenventos.repositories.ConferenceRepository;
import com.expoeventos.expoenventos.repositories.SessionRepository;
import com.expoeventos.expoenventos.repositories.SubscriptionRepository;
import com.expoeventos.expoenventos.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;

@Configuration
@Profile("test")
public class TestConfig implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private SubscriptionRepository subscriptionRepository;

    @Autowired
    private ConferenceRepository conferenceRepository;

    @Autowired
    private SessionRepository sessionRepository;


    @Override
    public void run(String...args) throws Exception{
        User u1 = new User(null,"Ana Clara","ana@gmail.com");
        User u2 = new User(null,"Pedro","pedro@gmail.com");

        Conference c1 = new Conference(null, "Tech Conference 2025", "São Paulo - SP");
        Conference c2 = new Conference(null, "Inova Summit", "Curitiba - PR");


        Session sess1 = new Session(null, "Inteligência Artificial", LocalDate.of(2025, 11, 20), LocalTime.of(9, 0), c1);
        Session sess2 = new Session(null, "Cidades Inteligentes", LocalDate.of(2025, 11, 21), LocalTime.of(14, 0), c1);


        Subscription s1 = new Subscription(null,u1,sess1);
        Subscription s2 = new Subscription(null,u2,sess2);

        userRepository.saveAll(Arrays.asList(u1,u2));
        conferenceRepository.saveAll(Arrays.asList(c1, c2));
        sessionRepository.saveAll(Arrays.asList(sess1, sess2));
        subscriptionRepository.saveAll(Arrays.asList(s1,s2));



    }
}
