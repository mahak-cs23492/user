package com.example.gemini__call.controller;

import com.example.gemini__call.model.UserModel;
import com.example.gemini__call.service.UserService;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins="*")
@RestController
public class UserController {
    private final UserService service;
    public UserController(UserService service) {
        this.service = service;
    }

    //create function API
    @PostMapping("/add-request")

    public UserModel addRequest( UserModel userModel){
        return service.addRequest(userModel);
    }
}