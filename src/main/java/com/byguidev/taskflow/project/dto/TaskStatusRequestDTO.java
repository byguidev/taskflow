package com.byguidev.taskflow.project.dto;

import com.byguidev.taskflow.project.model.constant.Status;
import jakarta.validation.constraints.NotNull;

public record TaskStatusRequestDTO(
        @NotNull(message = "O status não pode ser nulo.")
        Status status
) {
}