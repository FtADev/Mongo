package com.example.demo.mongo.service;

import com.example.demo.mongo.entity.MongoUser;
import com.example.demo.mongo.repository.UserMongoRepository;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MongoUserService {
    private final UserMongoRepository userRepository;

    public MongoUserService(UserMongoRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<MongoUser> findAll() {
        return userRepository.findAll();
    }

    public MongoUser save(MongoUser user) {
        return userRepository.save(user);
    }
}
