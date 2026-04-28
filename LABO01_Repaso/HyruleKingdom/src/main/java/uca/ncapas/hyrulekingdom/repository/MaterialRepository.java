package uca.ncapas.hyrulekingdom.repository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import uca.ncapas.hyrulekingdom.common.ListaMateriales;
import uca.ncapas.hyrulekingdom.domain.model.Material;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class MaterialRepository {

    private final ListaMateriales listaMateriales;

    public List<Material> findAll() {
        return listaMateriales.getMaterials();
    }

}