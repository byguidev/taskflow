package com.byguidev.taskflow.project.dto;

import jakarta.validation.constraints.Size;

import java.time.OffsetDateTime;
import java.util.UUID;

public record ProjectResponseDTO(
        UUID id,
        String name,
        String description,
        OffsetDateTime createdAt
) {
}