package com.lalafo.marketplace.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import com.lalafo.marketplace.entity.Item;
import com.lalafo.marketplace.repository.CategoryRepository;
import com.lalafo.marketplace.repository.ItemRepository;
import com.lalafo.marketplace.repository.UserRepository;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class ItemServiceTest {
  @Test
  void detailsIncrementsViewCount() {
    ItemRepository itemRepository = Mockito.mock(ItemRepository.class);
    Item item = new Item();
    item.setViewCount(2);
    when(itemRepository.findById(1L)).thenReturn(Optional.of(item));
    when(itemRepository.save(item)).thenReturn(item);

    ItemService service = new ItemService(itemRepository, Mockito.mock(UserRepository.class), Mockito.mock(CategoryRepository.class));
    Item updated = service.getDetails(1L);

    assertEquals(3, updated.getViewCount());
  }
}
