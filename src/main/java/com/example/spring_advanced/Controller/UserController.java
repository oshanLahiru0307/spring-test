package com.example.spring_advanced.Controller;

import com.example.spring_advanced.Entity.UserEntity;
import com.example.spring_advanced.Service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("auth/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/all")
    public ResponseEntity<List<UserEntity>> getAllUsers() {
        if(userService.getAllUsers().isEmpty()){
            return ResponseEntity.badRequest().body(null);
        }
        return ResponseEntity.ok().body(userService.getAllUsers());
    }



}
