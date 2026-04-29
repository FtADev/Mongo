package com.example.demo.mongo.service;

import com.example.demo.mongo.entity.MongoUser;
import com.example.demo.mongo.repository.UserMongoRepository;
import com.example.demo.mysql.entity.MysqlUser;
import com.example.demo.mysql.repository.UserMySqlRepository;
import org.modelmapper.ModelMapper;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MongoTaskService {
    final UserMySqlRepository mysqlRepository;
    final UserMongoRepository mongoRepository;

    final ModelMapper modelMapper;

    public MongoTaskService(UserMySqlRepository mysqlRepository, UserMongoRepository mongoRepository) {
        this.mysqlRepository = mysqlRepository;
        this.mongoRepository = mongoRepository;
        modelMapper = new ModelMapper();
    }

    @Scheduled(fixedRate = 60000)
    public void save() {
        System.out.println("Start Saving mongo task");
        mongoRepository.deleteAll();

        System.out.println("Delete all Records");
        List<MysqlUser> users = mysqlRepository.findAll();

        for (MysqlUser user : users) {
            MongoUser mongoUser = modelMapper.map(user, MongoUser.class);
            mongoRepository.save(mongoUser);
        }

        System.out.println("Finish Saving mongo task");
    }


}
