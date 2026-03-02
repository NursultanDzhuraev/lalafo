package com.lalafo.marketplace.entity;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
public class User {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String fullName;
  @Column(unique = true, nullable = false)
  private String email;
  private String phone;
  private String passwordHash;
  @Enumerated(EnumType.STRING)
  private Enums.UserStatus status = Enums.UserStatus.ACTIVE;
  @Enumerated(EnumType.STRING)
  private Enums.UserRole role = Enums.UserRole.USER;
  private Instant createdAt = Instant.now();

  @OneToMany(mappedBy = "seller")
  private List<Item> items = new ArrayList<>();

  public Long getId() { return id; }
  public String getFullName() { return fullName; }
  public void setFullName(String fullName) { this.fullName = fullName; }
  public String getEmail() { return email; }
  public void setEmail(String email) { this.email = email; }
  public String getPhone() { return phone; }
  public void setPhone(String phone) { this.phone = phone; }
  public String getPasswordHash() { return passwordHash; }
  public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }
  public Enums.UserStatus getStatus() { return status; }
  public void setStatus(Enums.UserStatus status) { this.status = status; }
  public Enums.UserRole getRole() { return role; }
  public void setRole(Enums.UserRole role) { this.role = role; }
  public Instant getCreatedAt() { return createdAt; }
}
