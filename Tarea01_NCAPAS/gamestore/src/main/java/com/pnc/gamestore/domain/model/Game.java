package com.pnc.gamestore.domain.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.pnc.gamestore.domain.enums.Classification;
import com.pnc.gamestore.domain.enums.Genre;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "video_games")
public class Game {

    @Id
    @Column
    private Integer id;

    @Column(nullable = false)
    @NotBlank
    private String name;

    @ElementCollection
    @Enumerated(EnumType.STRING)
    @NotEmpty
    private List<Genre> genre;

    @Enumerated(EnumType.STRING)
    @NotNull
    private Classification classification;

    @Column(name = "game_developer")
    @NotBlank
    private String dev;

    @OneToOne(mappedBy = "game")
    private GameDetails details;

    @OneToMany(mappedBy = "game")
    @JsonIgnoreProperties("game")
    private List<Reviews> reviews = new ArrayList<>();

    @ManyToMany
    @JoinTable(
            name = "game_platforms",
            joinColumns = @JoinColumn(name = "game_id"),
            inverseJoinColumns = @JoinColumn(name = "platform_id")
    )

    @NotEmpty
    @JsonIgnoreProperties("games")
    public List<Platforms> platforms = new ArrayList<>();
}