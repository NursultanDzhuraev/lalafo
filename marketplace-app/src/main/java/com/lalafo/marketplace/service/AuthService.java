package com.lalafo.marketplace.service;

import com.lalafo.marketplace.auth.JwtService;
import com.lalafo.marketplace.dto.AuthDtos;
import com.lalafo.marketplace.entity.User;
import com.lalafo.marketplace.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
  private final UserRepository userRepository;
  private final JwtService jwtService;
  private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

  public AuthService(UserRepository userRepository, JwtService jwtService) {
    this.userRepository = userRepository;
    this.jwtService = jwtService;
  }

  public AuthDtos.AuthResponse register(AuthDtos.RegisterRequest req) {
    User user = new User();
    user.setFullName(req.fullName());
    user.setEmail(req.email());
    user.setPhone(req.phone());
    user.setPasswordHash(encoder.encode(req.password()));
    User saved = userRepository.save(user);
    return new AuthDtos.AuthResponse(jwtService.generateToken(saved.getEmail(), saved.getRole().name()));
  }

  public AuthDtos.AuthResponse login(AuthDtos.LoginRequest req) {
    User user = userRepository.findByEmail(req.email()).orElseThrow();
    if (!encoder.matches(req.password(), user.getPasswordHash())) {
      throw new IllegalArgumentException("Invalid credentials");
    }
    return new AuthDtos.AuthResponse(jwtService.generateToken(user.getEmail(), user.getRole().name()));
  }
}
