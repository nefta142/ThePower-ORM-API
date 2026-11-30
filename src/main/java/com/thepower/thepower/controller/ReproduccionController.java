package com.thepower.thepower.controller;

import com.thepower.thepower.service.ReproduccionService;

import jakarta.servlet.http.HttpSession;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/canciones/{id}/reproducciones")
public class ReproduccionController {

    private final ReproduccionService reproduccionService;

    public ReproduccionController(
            ReproduccionService reproduccionService) {
        this.reproduccionService = reproduccionService;
    }

    @PostMapping("/inicio")
    public ResponseEntity<Map<String, String>> iniciar(
            @PathVariable int id,
            Authentication authentication,
            HttpSession session) {

        String token = reproduccionService.iniciar(
                id,
                authentication.getName(),
                session
        );

        return ResponseEntity.ok(
                Map.of("token", token)
        );
    }

    @PostMapping("/confirmar")
    public ResponseEntity<Void> confirmar(
            @PathVariable int id,
            @RequestBody Map<String, String> datos,
            Authentication authentication,
            HttpSession session) {

        String token = datos.get("token");

        if (token == null || token.isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        reproduccionService.confirmar(
                id,
                authentication.getName(),
                token,
                session
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .build();
    }

    @GetMapping("/total")
    public Map<String, Long> total(
            @PathVariable int id) {

        return Map.of(
                "reproducciones",
                reproduccionService.contar(id)
        );
    }
}