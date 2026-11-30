package com.thepower.thepower.controller;

import com.thepower.thepower.dto.CancionMasEscuchadaDTO;
import com.thepower.thepower.service.CancionPopularService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/canciones")
public class CancionPopularController {

    private final CancionPopularService cancionPopularService;

    public CancionPopularController(
            CancionPopularService cancionPopularService) {
        this.cancionPopularService = cancionPopularService;
    }

    @GetMapping("/mas-escuchadas")
    public List<CancionMasEscuchadaDTO> obtenerMasEscuchadas() {
        return cancionPopularService.obtenerMasEscuchadas();
    }
}
