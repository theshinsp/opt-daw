package com.example.actividad4.dto;

import lombok.*;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ArtistaDto {
    private Long id;
    private String nombre;
    private String pais;
    private List<CancionResumenDto> canciones;
}