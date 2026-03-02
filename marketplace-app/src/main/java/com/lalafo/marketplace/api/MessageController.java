package com.lalafo.marketplace.api;

import com.lalafo.marketplace.dto.MessageDtos;
import com.lalafo.marketplace.entity.Message;
import com.lalafo.marketplace.service.MessageService;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/messages")
public class MessageController {
  private final MessageService messageService;

  public MessageController(MessageService messageService) {
    this.messageService = messageService;
  }

  @PostMapping
  public Message send(@RequestHeader("X-User-Id") Long senderId, @RequestBody MessageDtos.MessageCreateRequest req) {
    return messageService.send(senderId, req);
  }

  @GetMapping("/conversation/{userId}")
  public List<Message> conversation(@RequestHeader("X-User-Id") Long requesterId, @PathVariable Long userId) {
    return messageService.conversation(requesterId, userId);
  }
}
