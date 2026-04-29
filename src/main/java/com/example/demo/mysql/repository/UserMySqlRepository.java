package com.example.demo.mysql.repository;

import com.example.demo.mysql.entity.MysqlUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserMySqlRepository extends JpaRepository<MysqlUser, Long> {
    List<MysqlUser> findByName(String name);
}

