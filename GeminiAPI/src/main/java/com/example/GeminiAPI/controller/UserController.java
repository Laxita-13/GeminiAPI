package com.example.GeminiAPI.controller;

import com.example.GeminiAPI.model.UserModel;
import com.example.GeminiAPI.service.userService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    private userService service;
    public UserController(userService service){
        this.service=service;
    }
    @PostMapping("/create-request")
    public UserModel createRequest(UserModel userRequest){
        return service.createRequest(userRequest);
    }
}
