package com.byguidev.taskflow.project.dto;

import com.byguidev.taskflow.project.model.ProjectModel;
import jakarta.validation.constraints.Size;

import java.time.OffsetDateTime;
import java.util.UUID;

public record ProjectResponseDTO(
        UUID id,
        String name,
        String description,
        OffsetDateTime createdAt
) {
    public ProjectResponseDTO(ProjectModel project) {
        this(
                project.getId(),
                project.getName(),
                project.getDescription(),
                project.getCreatedAt()
        );
    }
}