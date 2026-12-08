package com.byguidev.taskflow.project.dto;

import com.byguidev.taskflow.project.model.constant.Priority;
import com.byguidev.taskflow.project.model.constant.Status;

import java.time.LocalDate;

public record TaskFilterRequestDTO(
        Priority priority,
        Status status,
        LocalDate dueBefore
) {
}