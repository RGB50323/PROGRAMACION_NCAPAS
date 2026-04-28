package uca.ncapas.hyrulekingdom.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import uca.ncapas.hyrulekingdom.domain.enums.Category;
import uca.ncapas.hyrulekingdom.domain.enums.Effect;
import uca.ncapas.hyrulekingdom.domain.enums.Rarity;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Material {
    private String name;
    private Category category;
    private Effect effect;
    private double price;
    private String location;
    private Rarity rarity;
}
