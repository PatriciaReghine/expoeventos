package com.expoeventos.expoenventos.resources;

import com.expoeventos.expoenventos.entities.Conference;
import com.expoeventos.expoenventos.services.ConferenceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/conferences")
public class ConferenceResource {

    @Autowired
    private ConferenceService conferenceService;

    @GetMapping
    public ResponseEntity<List<Conference>> findAll() {
        List<Conference> list = conferenceService.findAll();
        return ResponseEntity.ok().body(list);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<Conference> findById(@PathVariable Long id) {
        Conference conference = conferenceService.findById(id);
        return ResponseEntity.ok().body(conference);
    }
}
