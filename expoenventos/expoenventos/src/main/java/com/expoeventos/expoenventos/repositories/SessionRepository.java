package com.expoeventos.expoenventos.repositories;

import com.expoeventos.expoenventos.entities.Session;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SessionRepository extends JpaRepository<Session, Long> {
}
