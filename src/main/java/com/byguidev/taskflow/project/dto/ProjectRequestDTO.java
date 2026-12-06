package com.byguidev.taskflow.project.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ProjectRequestDTO(
        @NotBlank(message = "O nome do projeto não pode ser nulo ou estar vazio.")
        @Size(max = 100, message = "O nome do projeto não pode ultrapassar 100 caracteres.")
        String name,
        String description
) {
}
