package com.example.bicis.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="bicicletas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Bicicleta {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    @NotBlank
    private String modelo;

    @Column
    @Enumerated(EnumType.STRING)
    private TipoBicicleta tipo;


}
