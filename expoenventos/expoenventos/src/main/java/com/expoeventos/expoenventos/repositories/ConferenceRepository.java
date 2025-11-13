package com.expoeventos.expoenventos.repositories;

import com.expoeventos.expoenventos.entities.Conference;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConferenceRepository extends JpaRepository<Conference, Long> {
}
