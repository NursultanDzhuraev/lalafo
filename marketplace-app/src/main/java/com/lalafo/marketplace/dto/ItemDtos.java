package com.lalafo.marketplace.dto;

import java.math.BigDecimal;

public class ItemDtos {
  public record ItemCreateRequest(String title, String description, BigDecimal price, String currency, String location, Long categoryId) {}
  public record ItemSearchRequest(Long category, BigDecimal minPrice, BigDecimal maxPrice, String location, String keyword, String sorting, int page, int size) {}
}
