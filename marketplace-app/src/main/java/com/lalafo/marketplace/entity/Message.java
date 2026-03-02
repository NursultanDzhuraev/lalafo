package com.lalafo.marketplace.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
public class Message {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @Column(columnDefinition = "TEXT")
  private String content;
  private Instant createdAt = Instant.now();
  private Boolean isRead = false;
  @ManyToOne private User sender;
  @ManyToOne private User receiver;
  @ManyToOne private Item item;

  public Long getId() { return id; }
  public String getContent() { return content; }
  public void setContent(String content) { this.content = content; }
  public Instant getCreatedAt() { return createdAt; }
  public Boolean getRead() { return isRead; }
  public void setRead(Boolean read) { isRead = read; }
  public User getSender() { return sender; }
  public void setSender(User sender) { this.sender = sender; }
  public User getReceiver() { return receiver; }
  public void setReceiver(User receiver) { this.receiver = receiver; }
  public Item getItem() { return item; }
  public void setItem(Item item) { this.item = item; }
}
