package com.example.GeminiAPI.service;

import com.example.GeminiAPI.model.UserModel;
import com.example.GeminiAPI.repository.userRepository;
import org.springframework.stereotype.Service;

@Service
public class userService {
    private userRepository repository;
    public userService(userRepository repository){
        this.repository=repository;
    }
    //Create
    public UserModel createRequest(UserModel req){
        req.setResponse(null);
        UserModel savedRequest =repository.save(req);
        String hardcodeResponse="This is a hardcoded Response.AI integration coming soon";
                savedRequest.setResponse(hardcodeResponse);
        UserModel finalSaved=repository.save(savedRequest);
        return finalSaved;
    }
}
