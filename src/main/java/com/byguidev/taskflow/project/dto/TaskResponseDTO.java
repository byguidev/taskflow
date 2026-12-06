package com.byguidev.taskflow.project.dto;

import com.byguidev.taskflow.project.model.constant.Priority;
import com.byguidev.taskflow.project.model.constant.Status;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;

public record TaskResponseDTO(
    UUID id,
    UUID projectId,
    String title,
    String description,
    Status status,
    Priority priority,
    LocalDate dueDate,
    OffsetDateTime createdAt,
    OffsetDateTime updatedAt
) {
}