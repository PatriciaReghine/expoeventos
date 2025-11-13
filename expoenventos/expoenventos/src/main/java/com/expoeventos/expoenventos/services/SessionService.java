package com.expoeventos.expoenventos.services;

import com.expoeventos.expoenventos.entities.Session;
import com.expoeventos.expoenventos.repositories.SessionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SessionService {

    @Autowired
    private SessionRepository sessionRepository;

    public List<Session> findAll() {
        return sessionRepository.findAll();
    }

    public Session findById(Long id) {
        Optional<Session> session = sessionRepository.findById(id);
        return session.orElseThrow(() -> new RuntimeException("Sessão não encontrada!"));
    }
}
