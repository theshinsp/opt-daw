package com.example.actividad4.service;

import com.example.actividad4.dto.ArtistaDto;
import com.example.actividad4.model.Artista;
import com.example.actividad4.repository.ArtistaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class ArtistaService {

    @Autowired
    private ArtistaRepository artistaRepository;


}
