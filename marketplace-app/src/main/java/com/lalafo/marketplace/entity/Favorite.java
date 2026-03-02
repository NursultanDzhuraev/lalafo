package com.lalafo.marketplace.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "item_id"}))
public class Favorite {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private Instant createdAt = Instant.now();
  @ManyToOne private User user;
  @ManyToOne private Item item;

  public Favorite() {}
  public Favorite(User user, Item item) { this.user = user; this.item = item; }
  public Long getId() { return id; }
  public User getUser() { return user; }
  public Item getItem() { return item; }
}
