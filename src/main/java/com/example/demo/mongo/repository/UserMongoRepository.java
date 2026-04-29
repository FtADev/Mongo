package com.example.demo.mongo.repository;

import com.example.demo.mongo.entity.MongoUser;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface UserMongoRepository extends MongoRepository<MongoUser, String> {
    List<MongoUser> findByName(String name);
}

