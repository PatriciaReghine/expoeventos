package com.expoeventos.expoenventos.resources;

import com.expoeventos.expoenventos.entities.Session;
import com.expoeventos.expoenventos.services.SessionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/session")
public class SessionResource {

    @Autowired
    private SessionService sessionService;

    @GetMapping
    public ResponseEntity<List<Session>> findAll() {
        List<Session> list = sessionService.findAll();
        return ResponseEntity.ok().body(list);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<Session> findById(@PathVariable Long id) {
        Session session = sessionService.findById(id);
        return ResponseEntity.ok().body(session);
    }
}
