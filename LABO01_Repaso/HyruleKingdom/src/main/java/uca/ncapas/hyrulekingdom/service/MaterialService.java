package uca.ncapas.hyrulekingdom.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uca.ncapas.hyrulekingdom.domain.enums.Rarity;
import uca.ncapas.hyrulekingdom.domain.model.Material;
import uca.ncapas.hyrulekingdom.repository.MaterialRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MaterialService {
    private final MaterialRepository materialRepository;

    public List<Material> materialsByPrice(){
       return materialRepository.findAll()
               .stream()
               .sorted((o1, o2) -> Double.compare(o2.getPrice(), o1.getPrice()))
               .toList();
    }

    public Material getExpensive() {
        return materialRepository.findAll()
                .stream()
                .max((o1, o2) -> Double.compare(o1.getPrice(), o2.getPrice()))
                .orElse(null);
    }

    public List<Material> getLegendaryMaterial(){
        return materialRepository.findAll()
                .stream()
                .filter(material -> material.getRarity() == Rarity.LEGENDARY)
                .toList();
    }

    public List<String> getDistinctLocations(){
        return materialRepository.findAll()
                .stream()
                .map(Material::getLocation)
                .distinct()
                .toList();
    }
}
