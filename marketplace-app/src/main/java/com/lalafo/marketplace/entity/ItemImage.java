package com.lalafo.marketplace.entity;

import jakarta.persistence.*;

@Entity
public class ItemImage {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String imagePath;
  private Integer orderIndex;
  @ManyToOne private Item item;
}
