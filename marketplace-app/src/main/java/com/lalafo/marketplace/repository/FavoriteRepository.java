package com.lalafo.marketplace.repository;

import com.lalafo.marketplace.entity.Favorite;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FavoriteRepository extends JpaRepository<Favorite, Long> {
  Optional<Favorite> findByUserIdAndItemId(Long userId, Long itemId);
  List<Favorite> findByUserId(Long userId);
}
