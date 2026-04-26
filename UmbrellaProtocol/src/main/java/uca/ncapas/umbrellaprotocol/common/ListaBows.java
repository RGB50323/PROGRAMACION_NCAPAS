package uca.ncapas.umbrellaprotocol.common;

import org.springframework.stereotype.Component;
import uca.ncapas.umbrellaprotocol.domain.enums.Location;
import uca.ncapas.umbrellaprotocol.domain.enums.State;
import uca.ncapas.umbrellaprotocol.domain.enums.Virus;
import uca.ncapas.umbrellaprotocol.domain.model.Bow;

import java.util.ArrayList;
import java.util.List;

@Component
public class ListaBows {
    private final List<Bow> bows;

    public ListaBows(){
        this.bows = new ArrayList<>();
        this.bows.add(Bow.builder()
                .name("Licker")
                .virus(Virus.TVIRUS)
                .dangerLevel(4)
                .weakPoint("Cabeza")
                .state(State.FREE)
                    .location(Location.COMMISSARIAT)
                .outbreakOrigin("Laboratorio de Química")
                .build());

        this.bows.add(Bow.builder()
                .name("Hunter")
                .virus(Virus.TVIRUS)
                .dangerLevel(3)
                .weakPoint("Cuello")
                .state(State.CONTAINED)
                .location(Location.MANSION)
                .outbreakOrigin("Laboratorio de Biología")
                .build());

        this.bows.add(Bow.builder()
                .name("Tyrant")
                .virus(Virus.GVIRUS)
                .dangerLevel(5)
                .weakPoint("Corazón expuesto")
                .state(State.FREE)
                .location(Location.LABORATORY)
                .outbreakOrigin("Laboratorio de Anatomía")
                .build());

        this.bows.add(Bow.builder()
                .name("Regenerador")
                .virus(Virus.PLAGUES)
                .dangerLevel(4)
                .weakPoint("Parásitos internos")
                .state(State.ELIMINATED)
                .location(Location.TOWN)
                .outbreakOrigin("Clínica Médica")
                .build());

        this.bows.add(Bow.builder()
                .name("Lady Dimitrescu Mutation")
                .virus(Virus.CADOU)
                .dangerLevel(5)
                .weakPoint("Torso")
                .state(State.FREE)
                .location(Location.MANSION)
                .outbreakOrigin("Laboratorio de Microbiología")
                .build());

        this.bows.add(Bow.builder()
                .name("Ganado")
                .virus(Virus.PLAGUES)
                .dangerLevel(2)
                .weakPoint("Cabeza")
                .state(State.FREE)
                .location(Location.TOWN)
                .outbreakOrigin("Aula Magna")
                .build());

        this.bows.add(Bow.builder()
                .name("Nemesis")
                .virus(Virus.TVIRUS)
                .dangerLevel(5)
                .weakPoint("Lanzacohetes mal acoplado")
                .state(State.CONTAINED)
                .location(Location.LABORATORY)
                .outbreakOrigin("Laboratorio de Física")
                .build());
    }

    public List<Bow> getBows() {
        return bows;
    }
}
