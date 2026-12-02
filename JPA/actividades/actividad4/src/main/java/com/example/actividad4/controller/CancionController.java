package com.example.actividad4.controller;

import com.example.actividad4.dto.CancionDto;
import com.example.actividad4.service.CancionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CancionController {

    @Autowired
    private CancionService cancionService;


}
