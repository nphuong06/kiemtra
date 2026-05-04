package org.example.hnk24cntt4nguyenthiphuong003.repository;

import org.example.hnk24cntt4nguyenthiphuong003.entity.GameItem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GameItemRepository extends JpaRepository<GameItem, Long> {
    Page<GameItem> findByItemNameContainingIgnoreCase(String keyword, Pageable pageable);
    List<GameItem> findByRarityId(Long rarityId);
    Page<GameItem> findByItemNameContainingIgnoreCaseAndRarityId(
          String keyword,
          Long rarityId,
          Pageable pageable,
    );
}
