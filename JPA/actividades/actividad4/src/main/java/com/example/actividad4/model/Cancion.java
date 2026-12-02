package com.example.actividad4.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="canciones")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Cancion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    @NotBlank
    private String titulo;

    @Column
    @Positive
    private Integer duracion;


    @ManyToOne
    @JoinColumn(name = "artista_id", nullable = false)
    private Artista artista;
}
