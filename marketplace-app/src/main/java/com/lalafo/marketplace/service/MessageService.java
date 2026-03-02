package com.lalafo.marketplace.service;

import com.lalafo.marketplace.dto.MessageDtos;
import com.lalafo.marketplace.entity.Item;
import com.lalafo.marketplace.entity.Message;
import com.lalafo.marketplace.entity.User;
import com.lalafo.marketplace.repository.ItemRepository;
import com.lalafo.marketplace.repository.MessageRepository;
import com.lalafo.marketplace.repository.UserRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class MessageService {
  private final MessageRepository messageRepository;
  private final UserRepository userRepository;
  private final ItemRepository itemRepository;

  public MessageService(MessageRepository messageRepository, UserRepository userRepository, ItemRepository itemRepository) {
    this.messageRepository = messageRepository;
    this.userRepository = userRepository;
    this.itemRepository = itemRepository;
  }

  public Message send(Long senderId, MessageDtos.MessageCreateRequest req) {
    User sender = userRepository.findById(senderId).orElseThrow();
    User receiver = userRepository.findById(req.receiverId()).orElseThrow();
    Item item = itemRepository.findById(req.itemId()).orElseThrow();
    Message message = new Message();
    message.setSender(sender);
    message.setReceiver(receiver);
    message.setItem(item);
    message.setContent(req.content());
    return messageRepository.save(message);
  }

  public List<Message> conversation(Long requesterId, Long otherUserId) {
    return messageRepository.findBySenderIdAndReceiverIdOrSenderIdAndReceiverIdOrderByCreatedAtAsc(
        requesterId, otherUserId, otherUserId, requesterId);
  }
}
