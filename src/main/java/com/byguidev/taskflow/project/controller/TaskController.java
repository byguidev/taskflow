package com.byguidev.taskflow.project.controller;

import com.byguidev.taskflow.project.dto.*;
import com.byguidev.taskflow.project.service.TaskService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/tasks")
@AllArgsConstructor
public class TaskController {
    private final TaskService service;

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> findById(@PathVariable UUID id) {
        TaskResponseDTO task = service.findById(id);
        return ResponseEntity.ok(task);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> updateById(@Valid @RequestBody TaskRequestDTO taskReq, @PathVariable UUID id) {
        TaskResponseDTO task = service.updateById(taskReq, id);
        return ResponseEntity.ok(task);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<TaskStatusResponseDTO> updateStatusById(@Valid @RequestBody TaskStatusRequestDTO status, @PathVariable UUID id) {
        TaskStatusResponseDTO task = service.updateStatusById(id, status);
        return ResponseEntity.ok(task);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> deleteById(@PathVariable UUID id) {
        TaskResponseDTO task = service.deleteById(id);
        return ResponseEntity.ok(task);
    }
}
