package com.lalafo.marketplace.dto;

public class AuthDtos {
  public record RegisterRequest(String fullName, String email, String phone, String password) {}
  public record LoginRequest(String email, String password) {}
  public record AuthResponse(String token) {}
}
