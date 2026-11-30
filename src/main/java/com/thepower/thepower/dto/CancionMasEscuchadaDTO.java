package com.thepower.thepower.dto;

public record CancionMasEscuchadaDTO(
        int idCancion,
        String titulo,
        String imagen,
        String audio,
        int idGenero,
        String genero,
        long reproducciones
) {}