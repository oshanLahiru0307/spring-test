package com.example.spring_advanced.Service;

import com.example.spring_advanced.Entity.UserEntity;
import com.example.spring_advanced.Repo.UserRepo;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class UserService {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepo userRepo, PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    public UserEntity createUser(UserEntity userEntity) {
        UserEntity newUserEntity = new UserEntity(
                userEntity.getUsername(),
                passwordEncoder.encode(userEntity.getPassword())
        );
        return userRepo.save(newUserEntity);
    }

    public UserEntity getUserByUserName(String username) {
        return userRepo.findByUsername(username).orElse(null);
    }

    public List<UserEntity> getAllUsers() {
        List<UserEntity> userList;
        try{
            userList = userRepo.findAll();
        }catch(Exception e){
            throw new RuntimeException("Failed to fetch users" + e.getMessage());
        }
        return  userList;
    }



}
