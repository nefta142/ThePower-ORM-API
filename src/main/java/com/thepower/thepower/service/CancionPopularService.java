package com.thepower.thepower.service;

import com.thepower.thepower.dto.CancionDTO;
import com.thepower.thepower.dto.CancionMasEscuchadaDTO;
import com.thepower.thepower.repository.CancionRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CancionPopularService {

    private final CancionRepository cancionRepository;
    private final CancionService cancionService;

    public CancionPopularService(
            CancionRepository cancionRepository,
            CancionService cancionService) {

        this.cancionRepository = cancionRepository;
        this.cancionService = cancionService;
    }

    @Transactional(readOnly = true)
    public List<CancionMasEscuchadaDTO> obtenerMasEscuchadas() {

        return cancionRepository
                .obtenerRankingReproducciones()
                .stream()
                .map(fila -> {

                    int idCancion = ((Number) fila[0]).intValue();
                    long total = ((Number) fila[1]).longValue();

                    CancionDTO cancion =
                            cancionService.obtenerPorId(idCancion);

                    return new CancionMasEscuchadaDTO(
                            cancion.idCancion(),
                            cancion.titulo(),
                            cancion.imagen(),
                            cancion.audio(),
                            cancion.idGenero(),
                            cancion.genero(),
                            total
                    );
                })
                .toList();
    }
}