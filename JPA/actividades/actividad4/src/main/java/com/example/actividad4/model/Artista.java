package com.example.actividad4.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="artistas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Artista {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    @NotBlank
    private String nombre;

    @Column
    private String pais;

    @OneToMany(mappedBy = "artista")
    private List<Cancion> canciones = new ArrayList<>();
}
