package com.lalafo.marketplace.api;

import com.lalafo.marketplace.dto.AuthDtos;
import com.lalafo.marketplace.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
  private final AuthService authService;

  public AuthController(AuthService authService) {
    this.authService = authService;
  }

  @PostMapping("/register")
  public AuthDtos.AuthResponse register(@RequestBody AuthDtos.RegisterRequest request) {
    return authService.register(request);
  }

  @PostMapping("/login")
  public AuthDtos.AuthResponse login(@RequestBody AuthDtos.LoginRequest request) {
    return authService.login(request);
  }
}
