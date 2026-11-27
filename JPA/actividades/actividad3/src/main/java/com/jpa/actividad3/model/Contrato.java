package com.jpa.actividad3.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "contrato")
public class Contrato {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID id;

    @Column(unique = true)
    @Pattern(regexp= "^[A-Z]{3}-\\d{6}$")
    @NotBlank
    private String codigoContrato;

    @Column(unique = true)
    @NotBlank
    @Email
    private String email;

    @Column(nullable = false)
    @Future
    private LocalDate fecha;

    @Column(precision = 12, scale = 2)
    @Positive
    @Min(100)
    private BigDecimal costeTotal;

    @Column
    @NotBlank
    @Size(min = 0, max = 50000)
    private Integer kmMax;


    @Column
    @Size(min = 20, max= 1000)
    private String descripcion;

    @Enumerated(EnumType.STRING)
    @Column
    private List<Categoria> categoria;

    @Column
    private Boolean aceptado = false;


}
