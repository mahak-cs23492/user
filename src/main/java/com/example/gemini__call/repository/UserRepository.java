package com.example.gemini__call.repository;

import com.example.gemini__call.model.UserModel;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface UserRepository extends MongoRepository <UserModel,String> {


}