package com.example.demo.mongo.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Setter
@Getter
@Accessors(chain = true)
@Document(collection = "users")
public class MongoUser {
    @Id
    private String id;
    private String name;
    private String email;

    // getters & setters
}

