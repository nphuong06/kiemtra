package org.example.hnk24cntt4nguyenthiphuong003.entity;

import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import org.springframework.data.annotation.Id;

public class GameItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String itemName;
    private String gameTitle;
    private Double marketPrice;
    private LocalDate dropDate;
    private String itemImage;
    private Boolean isTradeable;
    @Many ToOne(fetch = FetchType.LAZY)
        @JoinClumn(name = "rarity_id")
    private Rarity rarity;
}
