package org.example.hnk24cntt4nguyenthiphuong003.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.AnyDiscriminatorImplicitValues;

@Entity
@Table(name = "rarity")
public class Rarity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String name;
    private Double droprate;
    @OneToMany(mappedBy = "rarity", cascade = CascadeType.ALL)
    private List<GameItem> gameItems;
    public Rarity(){

    }
    public Rarity(String name, Double droprate){
        this.name = name;
        this.droprate = droprate;
    }
    public Long getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public Double getDropRate(){
        return dropRate;
    }
    public List<GameItem> getGameItems(){
        return gameItems;
    }
    public void setId(Long id){
        this.id = id;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setDropRate(Double dropRate){
        this.droprate = dropRate;
    }
    public void setGameItems(List<GameItem> gameItems){
        this.gameItems = gameItems;
    }
}
