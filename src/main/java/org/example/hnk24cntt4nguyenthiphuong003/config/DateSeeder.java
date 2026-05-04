package org.example.hnk24cntt4nguyenthiphuong003.config;

import org.example.hnk24cntt4nguyenthiphuong003.entity.GameItem;
import org.example.hnk24cntt4nguyenthiphuong003.entity.Rarity;
import org.example.hnk24cntt4nguyenthiphuong003.repository.GameItemRepository;
import org.example.hnk24cntt4nguyenthiphuong003.repository.RarityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DateSeeder implements CommandLineRunner {
    @Autowired
    private RarityRepository rarityRepo;
    @Autowired
    private GameItemRepository itemRepo;
    @Override
    public void run(String... args){
        if(rarityRepo.count() == 0){
            Rarity r1 = new Rarity();
            r1.setName("Common");
            r1.setDropRate(0.8);
            Rarity r2 = new Rarity();
            r2.setName("Rare");
            r2.setDropRate(0.15);
            Rarity r3 = new Rarity();
            r3.setName("Legendary");
            r3.setDropRate(0.05);
            rarityRepo.saveAll(List.of(r1, r2, r3));
            for(int i = 1; i <= 12; i++){
                GameItem item = new GameItem();
                item.setItemName("Item " + i);
                item.setGameTitle("Game ABC");
                item.setMarketPrice(100.0 + i);
                item.setDropDate(LocalDate.now());
                item.setIsTradeable(true);
                item.setRarity(i % 3 == 0 ? r3 : (i % 2 == 0 ? r2 : r1));
                itemRepo.save(item);
            }
        }
    }
}
