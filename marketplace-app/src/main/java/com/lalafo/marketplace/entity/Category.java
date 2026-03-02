package com.lalafo.marketplace.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
public class Category {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String name;
  private String slug;
  @ManyToOne
  private Category parent;
  private Instant createdAt = Instant.now();

  public Long getId() { return id; }
  public String getName() { return name; }
  public void setName(String name) { this.name = name; }
  public String getSlug() { return slug; }
  public void setSlug(String slug) { this.slug = slug; }
  public Category getParent() { return parent; }
  public void setParent(Category parent) { this.parent = parent; }
}
