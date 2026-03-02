package com.lalafo.marketplace.api;

import com.lalafo.marketplace.dto.ItemDtos;
import com.lalafo.marketplace.entity.Favorite;
import com.lalafo.marketplace.entity.Item;
import com.lalafo.marketplace.service.FavoriteService;
import com.lalafo.marketplace.service.ItemService;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ItemController {
  private final ItemService itemService;
  private final FavoriteService favoriteService;

  public ItemController(ItemService itemService, FavoriteService favoriteService) {
    this.itemService = itemService;
    this.favoriteService = favoriteService;
  }

  @PostMapping("/items")
  public Item create(@RequestHeader("X-User-Id") Long userId, @RequestBody ItemDtos.ItemCreateRequest req) {
    return itemService.create(userId, req);
  }

  @GetMapping("/items/{id}")
  public Item details(@PathVariable Long id) {
    return itemService.getDetails(id);
  }

  @GetMapping("/items/search")
  public Page<Item> search(
      @RequestParam(required = false) Long category,
      @RequestParam(required = false) BigDecimal minPrice,
      @RequestParam(required = false) BigDecimal maxPrice,
      @RequestParam(required = false) String location,
      @RequestParam(required = false) String keyword,
      @RequestParam(defaultValue = "date") String sorting,
      @RequestParam(defaultValue = "0") int page,
      @RequestParam(defaultValue = "20") int size
  ) {
    return itemService.search(new ItemDtos.ItemSearchRequest(category, minPrice, maxPrice, location, keyword, sorting, page, size));
  }

  @PostMapping("/items/{id}/favorite")
  public Favorite addFavorite(@RequestHeader("X-User-Id") Long userId, @PathVariable Long id) {
    return favoriteService.add(userId, id);
  }

  @DeleteMapping("/items/{id}/favorite")
  public void removeFavorite(@RequestHeader("X-User-Id") Long userId, @PathVariable Long id) {
    favoriteService.remove(userId, id);
  }

  @GetMapping("/users/{id}/favorites")
  public List<Favorite> favorites(@PathVariable Long id) {
    return favoriteService.getByUser(id);
  }
}
