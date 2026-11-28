package com.thepower.thepower.controller;

import com.thepower.thepower.dto.GeneroRequestDTO;
import com.thepower.thepower.entity.Genero;
import com.thepower.thepower.service.GeneroService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/generos")
public class GeneroController {

    private final GeneroService generoService;

    public GeneroController(GeneroService generoService) {
        this.generoService = generoService;
    }

    @GetMapping
    public List<Genero> listar() {
        return generoService.listar();
    }

    @GetMapping("/{id}")
    public Genero obtenerPorId(@PathVariable int id) {
        return generoService.obtenerPorId(id);
    }

    @PostMapping
    public ResponseEntity<Genero> crear(
            @Valid @RequestBody GeneroRequestDTO datos) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(generoService.crear(datos));
    }

    @PutMapping("/{id}")
    public Genero modificar(
            @PathVariable int id,
            @Valid @RequestBody GeneroRequestDTO datos) {

        return generoService.modificar(id, datos);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @PathVariable int id) {

        generoService.eliminar(id);

        return ResponseEntity.noContent().build();
    }
}


