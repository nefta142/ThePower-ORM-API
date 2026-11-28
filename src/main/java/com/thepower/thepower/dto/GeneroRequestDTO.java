package com.thepower.thepower.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record GeneroRequestDTO(
        @NotBlank
        @Size(max = 50)
        String tipo
) {}