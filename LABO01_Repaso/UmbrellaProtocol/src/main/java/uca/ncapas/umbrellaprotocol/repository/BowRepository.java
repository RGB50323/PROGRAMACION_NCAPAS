package uca.ncapas.umbrellaprotocol.repository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import uca.ncapas.umbrellaprotocol.common.ListaBows;
import uca.ncapas.umbrellaprotocol.domain.model.Bow;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class BowRepository {
    private  final ListaBows listaBows;

    public List<Bow> findAll(){
        return listaBows.getBows();
    }

}
