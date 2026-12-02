package com.example.actividad4.service;

import com.example.actividad4.dto.CancionDto;
import com.example.actividad4.model.Artista;
import com.example.actividad4.model.Cancion;
import com.example.actividad4.repository.ArtistaRepository;
import com.example.actividad4.repository.CancionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.stream.Collectors;

@Service
public class CancionService {

    @Autowired
    private CancionRepository cancionRepository;

    @Autowired
    private ArtistaRepository artistaRepository;

}
