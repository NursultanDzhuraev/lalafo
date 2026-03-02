package com.lalafo.marketplace.service;

import com.lalafo.marketplace.dto.ItemDtos;
import com.lalafo.marketplace.entity.Category;
import com.lalafo.marketplace.entity.Item;
import com.lalafo.marketplace.entity.User;
import com.lalafo.marketplace.repository.CategoryRepository;
import com.lalafo.marketplace.repository.ItemRepository;
import com.lalafo.marketplace.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class ItemService {
  private final ItemRepository itemRepository;
  private final UserRepository userRepository;
  private final CategoryRepository categoryRepository;

  public ItemService(ItemRepository itemRepository, UserRepository userRepository, CategoryRepository categoryRepository) {
    this.itemRepository = itemRepository;
    this.userRepository = userRepository;
    this.categoryRepository = categoryRepository;
  }

  public Item create(Long sellerId, ItemDtos.ItemCreateRequest req) {
    User seller = userRepository.findById(sellerId).orElseThrow();
    Category category = categoryRepository.findById(req.categoryId()).orElseThrow();
    Item item = new Item();
    item.setTitle(req.title());
    item.setDescription(req.description());
    item.setPrice(req.price());
    item.setCurrency(req.currency());
    item.setLocation(req.location());
    item.setSeller(seller);
    item.setCategory(category);
    return itemRepository.save(item);
  }

  public Item getDetails(Long itemId) {
    Item item = itemRepository.findById(itemId).orElseThrow();
    item.setViewCount(item.getViewCount() + 1);
    return itemRepository.save(item);
  }

  public Page<Item> search(ItemDtos.ItemSearchRequest req) {
    String key = req.keyword() == null ? "" : req.keyword();
    Sort sort = "price".equalsIgnoreCase(req.sorting()) ? Sort.by("price") : Sort.by("createdAt").descending();
    return itemRepository.findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(key, key, PageRequest.of(req.page(), req.size(), sort));
  }
}
