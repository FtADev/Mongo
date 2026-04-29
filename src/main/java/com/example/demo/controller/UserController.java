package com.example.demo.controller;

import com.example.demo.mysql.entity.MysqlUser;
import com.example.demo.mysql.service.MysqlUserService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    final MysqlUserService userService;

    public UserController(MysqlUserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<MysqlUser> getAll() {
        return userService.findAll();
    }

    @PostMapping
    public MysqlUser addUser(@RequestBody MysqlUser user) {
        return userService.save(user);
    }
}

