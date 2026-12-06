package com.byguidev.taskflow.project.dto;

import com.byguidev.taskflow.project.model.constant.Priority;
import com.byguidev.taskflow.project.model.constant.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.UUID;

public record TaskRequestDTO(
        @NotBlank(message = "O título da tarefa não pode ser nulo ou vazio.")
        @Size(min = 3, max = 120, message = "O título da tarefa deve ter entre 3 e 120 caracteres.")
        String title,

        String description,
        Status status,
        Priority priority,
        LocalDate dueDate
) {
}
