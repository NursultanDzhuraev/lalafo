package com.lalafo.marketplace.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Item {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String title;
  @Column(columnDefinition = "TEXT")
  private String description;
  private BigDecimal price;
  private String currency;
  @Enumerated(EnumType.STRING)
  private Enums.ItemStatus status = Enums.ItemStatus.DRAFT;
  private String location;
  private Instant createdAt = Instant.now();
  private Integer viewCount = 0;
  @ManyToOne private User seller;
  @ManyToOne private Category category;
  @OneToMany(mappedBy = "item", cascade = CascadeType.ALL)
  private List<ItemImage> images = new ArrayList<>();

  public Long getId() { return id; }
  public String getTitle() { return title; }
  public void setTitle(String title) { this.title = title; }
  public String getDescription() { return description; }
  public void setDescription(String description) { this.description = description; }
  public BigDecimal getPrice() { return price; }
  public void setPrice(BigDecimal price) { this.price = price; }
  public String getCurrency() { return currency; }
  public void setCurrency(String currency) { this.currency = currency; }
  public Enums.ItemStatus getStatus() { return status; }
  public void setStatus(Enums.ItemStatus status) { this.status = status; }
  public String getLocation() { return location; }
  public void setLocation(String location) { this.location = location; }
  public Integer getViewCount() { return viewCount; }
  public void setViewCount(Integer viewCount) { this.viewCount = viewCount; }
  public User getSeller() { return seller; }
  public void setSeller(User seller) { this.seller = seller; }
  public Category getCategory() { return category; }
  public void setCategory(Category category) { this.category = category; }
}
