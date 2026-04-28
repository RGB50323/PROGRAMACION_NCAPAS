package uca.ncapas.umbrellaprotocol.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uca.ncapas.umbrellaprotocol.domain.enums.State;
import uca.ncapas.umbrellaprotocol.domain.enums.Virus;
import uca.ncapas.umbrellaprotocol.domain.model.Bow;
import uca.ncapas.umbrellaprotocol.repository.BowRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BowService {
    private final BowRepository bowRepository;

    public List<Bow> getByVirus(Virus virus){
        return bowRepository.findAll()
                .stream()
                .filter(bow -> bow.getVirus() == virus)
                .toList();
    }

    public List<Bow> getVirusByState(State state){
        return bowRepository.findAll()
                .stream()
                .filter(bow -> bow.getState() == state)
                .toList();
    }

    public List<Virus> getActiveVirus() {
        return bowRepository.findAll()
                .stream()
                .filter(bow -> bow.getState() == State.FREE)
                .map(Bow::getVirus)
                .distinct()
                .toList();
    }

}
