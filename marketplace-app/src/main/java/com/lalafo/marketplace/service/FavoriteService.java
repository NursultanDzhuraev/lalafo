package com.lalafo.marketplace.service;

import com.lalafo.marketplace.entity.Favorite;
import com.lalafo.marketplace.entity.Item;
import com.lalafo.marketplace.entity.User;
import com.lalafo.marketplace.repository.FavoriteRepository;
import com.lalafo.marketplace.repository.ItemRepository;
import com.lalafo.marketplace.repository.UserRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class FavoriteService {
  private final FavoriteRepository favoriteRepository;
  private final UserRepository userRepository;
  private final ItemRepository itemRepository;

  public FavoriteService(FavoriteRepository favoriteRepository, UserRepository userRepository, ItemRepository itemRepository) {
    this.favoriteRepository = favoriteRepository;
    this.userRepository = userRepository;
    this.itemRepository = itemRepository;
  }

  public Favorite add(Long userId, Long itemId) {
    favoriteRepository.findByUserIdAndItemId(userId, itemId).ifPresent(f -> { throw new IllegalArgumentException("Already in favorites"); });
    User user = userRepository.findById(userId).orElseThrow();
    Item item = itemRepository.findById(itemId).orElseThrow();
    return favoriteRepository.save(new Favorite(user, item));
  }

  public void remove(Long userId, Long itemId) {
    Favorite favorite = favoriteRepository.findByUserIdAndItemId(userId, itemId).orElseThrow();
    favoriteRepository.delete(favorite);
  }

  public List<Favorite> getByUser(Long userId) {
    return favoriteRepository.findByUserId(userId);
  }
}
