package com.expoeventos.expoenventos.services;

import com.expoeventos.expoenventos.entities.User;
import com.expoeventos.expoenventos.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public List<User> findAllUsers(){
        return userRepository.findAll();
    }


}
