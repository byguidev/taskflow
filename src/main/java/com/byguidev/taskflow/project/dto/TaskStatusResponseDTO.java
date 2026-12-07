package com.byguidev.taskflow.project.dto;

import com.byguidev.taskflow.project.model.TaskModel;
import com.byguidev.taskflow.project.model.constant.Status;

import java.util.UUID;

public record TaskStatusResponseDTO(
        UUID id,
        Status status
) {
    public TaskStatusResponseDTO(TaskModel task) {
        this(
                task.getId(),
                task.getStatus()
        );
    }
}