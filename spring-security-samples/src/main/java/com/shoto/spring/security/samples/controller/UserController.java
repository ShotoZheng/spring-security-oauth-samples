package com.shoto.spring.security.samples.controller;

import com.shoto.spring.security.samples.entity.User;
import com.shoto.spring.security.samples.service.UserService;
import jakarta.annotation.Resource;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Resource
    public UserService userService;

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/list")
    public List<User> getList() {
        return userService.list();
    }

    @PostMapping("/add")
    public void add(@RequestBody User user){
        userService.saveUserDetails(user);
    }
}