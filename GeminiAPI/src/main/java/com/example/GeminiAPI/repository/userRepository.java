package com.example.GeminiAPI.repository;

import com.example.GeminiAPI.model.UserModel;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface userRepository extends MongoRepository<UserModel,String> {

}
