package com.example.demo.mongo.service;

import com.example.demo.mongo.entity.MongoUser;
import com.example.demo.mongo.repository.UserMongoRepository;
import com.example.demo.mysql.entity.MysqlUser;
import com.example.demo.mysql.repository.UserMySqlRepository;
import com.example.demo.task.ITaskService;
import org.modelmapper.ModelMapper;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service("mongoTaskService")
public class MongoTaskService implements ITaskService {
    final UserMySqlRepository mysqlRepository;
    final UserMongoRepository mongoRepository;

    final ModelMapper modelMapper;

    public MongoTaskService(UserMySqlRepository mysqlRepository, UserMongoRepository mongoRepository) {
        this.mysqlRepository = mysqlRepository;
        this.mongoRepository = mongoRepository;
        modelMapper = new ModelMapper();
    }

//    @Scheduled(fixedRate = 60000)
    @Override
    public void execute() {
        LocalDateTime now = LocalDateTime.now();
        System.out.println("now = " + now);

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
