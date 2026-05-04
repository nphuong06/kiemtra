package org.example.hnk24cntt4nguyenthiphuong003.controller;

import org.example.hnk24cntt4nguyenthiphuong003.entity.GameItem;
import org.example.hnk24cntt4nguyenthiphuong003.entity.Rarity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/rarities")
public class RarityController {
    @Autowired
    private RarityRepository rarityRepo;
    @Autowired
    private GameItemRepository itemRepo;
    @GetMapping
    public String list(Model model){
        List<Rarity> rarities = rarityRepo.findAll();
        model.addAttribute("rarities", rarities);
        return "rarity/list";
    }
    @GetMapping("/create")
    public String createForm(Model model){
        model.addAttribute("rarity", new Rarity());
        return "rarity/form";
    }
    @PostMapping("/save")
    public String save (@ModelAttribute Rarity rarity){
        rarityRepo.save(rarity);
        return "redirect:/rarities";
    }
    @GetMapping("/edit/{id}")
    public String edit (@PathVariable Long id, Model model){
        Rarity rarity = rarityRepo.findById(id).orElse(null);
        model.addAttribute("rarity", rarity);
        return "rarity/form";
    }
    @Transactional
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        Rarity rarity = rarityRepo.findById(id).orElse(null);
        if(rarity != null){
            List<GameItem> items = itemRepo.findAll();
            for(GameItem item : items){
                if(item.getRarity() != null && item.getRarity().getId().equals(id)){
                    item.setRarity(null);
                    itemRepo.save(item);
                }
            }
            rarityRepo.deleteById(id);
        }
        return "redirect:/rarities";
    }

}
