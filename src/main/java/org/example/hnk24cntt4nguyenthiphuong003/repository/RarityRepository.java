package org.example.hnk24cntt4nguyenthiphuong003.repository;

import org.example.hnk24cntt4nguyenthiphuong003.entity.GameItem;
import org.example.hnk24cntt4nguyenthiphuong003.entity.Rarity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RarityRepository extends JpaRepository<GameItem, Long> {
    Optional<Rarity> findByName(String name);
    Optional<Rarity> findByNameIgnoreCase(String name);
    boolean existByName(String name);
}
