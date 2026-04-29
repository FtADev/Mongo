package com.example.demo.mongo.repository;

import com.example.demo.mongo.entity.MongoUser;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface UserMongoRepository extends MongoRepository<MongoUser, String> {
    List<MongoUser> findByName(String name);
}

