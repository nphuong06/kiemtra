package org.example.hnk24cntt4nguyenthiphuong003.controller;

import org.example.hnk24cntt4nguyenthiphuong003.entity.GameItem;
import org.example.hnk24cntt4nguyenthiphuong003.repository.RarityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

public class GameItemController {
    @Autowired
    private GameItemController repo;
    @Autowired
    private RarityRepository rarityRepo;
    @GetMapping
    public String list (Model model,
                        @RequestParam(defaultValue = "0") int page){
        Page<GameItem> items = repo.findAll(PageRequest.of(page, 5));
        model.addAttribute("items", items);
        return "item/lists";
    }
    @GetMapping("/create")
    public String createForm(Model model){
        model.addAttribute("item", new GameItem());
        model.addAttribute("rarities", rarityRepo.findAll());
        return "item/form";
    }
    @PostMapping("/save")
    public String save (@ModelAttribute GameItem){
        repo.save(item);
        return "redirect:/items";
    }
    @GetMapping("/delete/{id}")
    public String delete (@PathVariable Long id){
        repo.deleteById(id);
        return "redirect:/items";
    }


}
