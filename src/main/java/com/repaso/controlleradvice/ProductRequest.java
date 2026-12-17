package com.repaso.controlleradvice;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record ProductRequest(
        @NotBlank(message = "El nombre es obligatorio") String name,
        @Positive(message = "El precio debe ser positivo") double price
) {}
