package com.example.spring_advanced.Controller;

import com.example.spring_advanced.DTO.LoginRequestDTO;
import com.example.spring_advanced.DTO.LoginResponseDTO;
import com.example.spring_advanced.DTO.RegisterRequestDTO;
import com.example.spring_advanced.DTO.RegisterResponseDTO;
import com.example.spring_advanced.Entity.UserEntity;
import com.example.spring_advanced.Service.AuthServices;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthServices authServices;

    public AuthController(AuthServices authServices) {
        this.authServices = authServices;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO loginRequestDTO) {
        if(authServices.login(loginRequestDTO).getError()!=null){
            return ResponseEntity.badRequest().body(authServices.login(loginRequestDTO));
        }
        return ResponseEntity.ok().body(authServices.login(loginRequestDTO));
    }


    @PostMapping("/register")
    public ResponseEntity<RegisterResponseDTO> register(@RequestBody RegisterRequestDTO registerRequestDTO) {
        RegisterResponseDTO response = authServices.register(registerRequestDTO);
        if(response.getError()!=null){
            return ResponseEntity.badRequest().body(response);
        }
        return ResponseEntity.ok().body(response);
    }
}
