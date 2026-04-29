package com.example.demo.mysql.service;

import com.example.demo.mysql.entity.MysqlUser;
import com.example.demo.mysql.repository.UserMySqlRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MysqlUserService {
    private final UserMySqlRepository userRepository;

    public MysqlUserService(UserMySqlRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<MysqlUser> findAll() {
        return userRepository.findAll();
    }

    public MysqlUser save(MysqlUser user) {
        return userRepository.save(user);
    }
}
