package uca.ncapas.umbrellaprotocol.domain.model;

import lombok.*;
import uca.ncapas.umbrellaprotocol.domain.enums.Location;
import uca.ncapas.umbrellaprotocol.domain.enums.State;
import uca.ncapas.umbrellaprotocol.domain.enums.Virus;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Bow {
    private String name;
    private Virus virus;
    private int dangerLevel;
    private String weakPoint;
    private State state;
    private Location location;
    private String outbreakOrigin;
}
