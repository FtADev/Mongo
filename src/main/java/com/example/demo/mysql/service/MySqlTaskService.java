package com.example.demo.mysql.service;

import com.example.demo.mysql.entity.MysqlUser;
import com.example.demo.mysql.repository.UserMySqlRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
public class MySqlTaskService {

    Random random = new Random();

    final UserMySqlRepository userRepository;

    public MySqlTaskService(UserMySqlRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Scheduled(fixedRate = 30000)
    public void save() {
        LocalDateTime now = LocalDateTime.now();
        System.out.println("now = " + now);
        System.out.println("Start Saving mysql task");
        int randomInt = random.nextInt(1000);
        MysqlUser user = new MysqlUser().setName("user " + randomInt).setEmail("user" + randomInt + "@gmail.com");
        userRepository.save(user);
        System.out.println("Finish saving mysql task");
    }

}
