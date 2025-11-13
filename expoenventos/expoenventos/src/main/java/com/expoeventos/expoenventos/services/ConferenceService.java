package com.expoeventos.expoenventos.services;

import com.expoeventos.expoenventos.entities.Conference;
import com.expoeventos.expoenventos.repositories.ConferenceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ConferenceService {

    @Autowired
    private ConferenceRepository conferenceRepository;

    public List<Conference> findAll() {
        return conferenceRepository.findAll();
    }

    public Conference findById(Long id) {
        Optional<Conference> conference = conferenceRepository.findById(id);
        return conference.orElseThrow(() -> new RuntimeException("Conferência não encontrada!"));
    }
}
