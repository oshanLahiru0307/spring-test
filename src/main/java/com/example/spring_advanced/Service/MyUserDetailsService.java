package com.example.spring_advanced.Service;

import com.example.spring_advanced.Entity.UserEntity;
import com.example.spring_advanced.Repo.UserRepo;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {

    private final UserRepo userRepo;

    public MyUserDetailsService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        UserEntity existingUser = userRepo.findByUsername(username).orElse(null);
        if (existingUser == null) {
            throw new UsernameNotFoundException("User not found with username: " + username);
        }

        UserDetails user = User.builder()
                .username(existingUser.getUsername())
                .password(existingUser.getPassword())
                .build();

        return user;
    }
}
