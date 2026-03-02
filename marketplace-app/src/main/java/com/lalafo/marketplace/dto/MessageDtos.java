package com.lalafo.marketplace.dto;

public class MessageDtos {
  public record MessageCreateRequest(Long receiverId, Long itemId, String content) {}
}
