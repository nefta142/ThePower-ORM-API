package com.thepower.thepower.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AgregarColaboradorDTO(
        @NotBlank
        @Size(max = 25)
        String nombreUsuario
) {}

