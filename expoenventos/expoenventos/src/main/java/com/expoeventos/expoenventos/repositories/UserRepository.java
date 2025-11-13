package com.expoeventos.expoenventos.repositories;

import com.expoeventos.expoenventos.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
