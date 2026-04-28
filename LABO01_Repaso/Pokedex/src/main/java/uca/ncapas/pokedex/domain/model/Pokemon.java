package uca.ncapas.pokedex.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import uca.ncapas.pokedex.domain.enums.Region;
import uca.ncapas.pokedex.domain.enums.Type;
import uca.ncapas.pokedex.domain.enums.Zone;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pokemon {
    private String name;
    private Type type;
    private List<Type> weakness;
    private List<Zone> zones;
    private Region region;
}