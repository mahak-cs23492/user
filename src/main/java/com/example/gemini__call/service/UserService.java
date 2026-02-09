package com.example.gemini__call.service;

import com.example.gemini__call.model.UserModel;
import com.example.gemini__call.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    //    create
    public UserModel addRequest(UserModel userModel){

        return repository.save(userModel);
    }
}