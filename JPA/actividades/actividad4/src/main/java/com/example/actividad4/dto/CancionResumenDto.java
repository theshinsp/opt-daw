package com.example.actividad4.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CancionResumenDto {
    private Long id;
    private String titulo;
    private Integer duracion;
}