package com.example.demo.mysql.repository;

import com.example.demo.mysql.entity.MysqlUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserMySqlRepository extends JpaRepository<MysqlUser, Long> {
    List<MysqlUser> findByName(String name);
}

