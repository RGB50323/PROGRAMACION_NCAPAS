package com.pnc.gamestore.domain.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "platforms")
public class Platforms {

    @Id
    @Column
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(unique = true, nullable = false)
    @NotBlank
    private String name;

    @Column
    @NotBlank
    private String company;

    @JsonIgnore
    @ManyToMany(mappedBy = "platforms")
    @JsonIgnoreProperties("platforms")
    private List<Game> games = new ArrayList<>();

}
