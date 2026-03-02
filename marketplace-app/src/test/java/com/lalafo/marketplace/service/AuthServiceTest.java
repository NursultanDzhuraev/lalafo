package com.lalafo.marketplace.service;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import com.lalafo.marketplace.auth.JwtService;
import com.lalafo.marketplace.dto.AuthDtos;
import com.lalafo.marketplace.entity.User;
import com.lalafo.marketplace.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class AuthServiceTest {
  @Test
  void registerReturnsToken() {
    UserRepository userRepository = Mockito.mock(UserRepository.class);
    JwtService jwtService = Mockito.mock(JwtService.class);
    User saved = new User();
    saved.setEmail("a@b.com");
    when(userRepository.save(any(User.class))).thenReturn(saved);
    when(jwtService.generateToken(any(), any())).thenReturn("token");

    AuthService service = new AuthService(userRepository, jwtService);
    AuthDtos.AuthResponse response = service.register(new AuthDtos.RegisterRequest("A", "a@b.com", "555", "pass"));

    assertNotNull(response.token());
  }
}
