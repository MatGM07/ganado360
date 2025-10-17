package com.ganado.auth.service;

import com.ganado.auth.client.UserClient;
import com.ganado.auth.dto.AuthRequest;
import com.ganado.auth.dto.AuthResponse;
import com.ganado.auth.dto.LoginRequest;
import com.ganado.auth.model.User;
import com.ganado.auth.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserClient userClient;
    private final JwtUtil jwtUtil;

    public AuthResponse register(AuthRequest request) {
        User existing = userClient.getByEmail(request.getEmail());
        if (existing != null) {
            throw new RuntimeException("El correo ya está registrado");
        }

        User user = new User(null, request.getEmail(), request.getPassword(), request.getName());
        userClient.createUser(user);
        String token = jwtUtil.generateToken(request.getEmail());
        return new AuthResponse(token);
    }

    public AuthResponse login(LoginRequest request) {
        User user = userClient.getByEmail(request.getEmail());
        if (user == null || !user.getPassword().equals(request.getPassword())) {
            throw new RuntimeException("Credenciales inválidas");
        }
        String token = jwtUtil.generateToken(user.getEmail());
        return new AuthResponse(token);
    }
}
