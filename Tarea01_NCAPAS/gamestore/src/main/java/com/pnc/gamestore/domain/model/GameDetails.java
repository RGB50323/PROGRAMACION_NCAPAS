package com.pnc.gamestore.domain.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "game_details")
public class GameDetails {

    @Id
    @Column
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(length = 2000)
    @NotBlank
    private String about;

    @Column
    @NotNull
    private Integer publishYear;

    @OneToOne
    @JsonIgnoreProperties({"details", "reviews", "platforms"})
    @JsonIgnore
    @JoinColumn(name = "game_id", unique = true)
    private Game game;

}
