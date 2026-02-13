package com.example.spring_advanced.Repo;

import com.example.spring_advanced.Entity.PasswordResetTokenEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PasswordResetTokenRepo extends MongoRepository<PasswordResetTokenEntity, String> {

    Optional<PasswordResetTokenEntity> findByToken(String token);

    void deleteByToken(String token);
}

