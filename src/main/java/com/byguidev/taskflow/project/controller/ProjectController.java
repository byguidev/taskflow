package com.byguidev.taskflow.project.controller;

import com.byguidev.taskflow.project.dto.*;
import com.byguidev.taskflow.project.service.ProjectService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/projects")
@AllArgsConstructor
public class ProjectController {
    private final ProjectService service;

    @GetMapping
    public ResponseEntity<Page<ProjectResponseDTO>> findAll(Pageable pageable) {
        Page<ProjectResponseDTO> projects = service.findAll(pageable);
        return ResponseEntity.ok(projects);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjectResponseDTO> findById(@PathVariable UUID id) {
        ProjectResponseDTO project = service.findById(id);
        return ResponseEntity.ok(project);
    }

    @GetMapping("/{id}/tasks")
    public ResponseEntity<Page<TaskResponseDTO>> findAllTasks(@Valid @ModelAttribute TaskFilterRequestDTO filters, Pageable pageable, @PathVariable UUID id) {
        Page<TaskResponseDTO> tasks = service.findAllTasks(filters, pageable, id);
        return ResponseEntity.ok(tasks);
    }

    @PostMapping
    public ResponseEntity<ProjectResponseDTO> create(@Valid @RequestBody ProjectRequestDTO projectReq) {
        ProjectResponseDTO project = service.create(projectReq);
        return ResponseEntity.status(HttpStatus.CREATED).body(project);
    }

    @PostMapping("/{id}/tasks")
    public ResponseEntity<TaskResponseDTO> createTask(@Valid @RequestBody TaskRequestDTO taskReq, @PathVariable UUID id) {
        TaskResponseDTO task = service.createTask(taskReq, id);
        return ResponseEntity.status(HttpStatus.CREATED).body(task);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProjectResponseDTO> updateById(@Valid @RequestBody ProjectRequestDTO projectReq, @PathVariable UUID id) {
        ProjectResponseDTO project = service.updateById(id, projectReq);
        return ResponseEntity.ok(project);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ProjectResponseDTO> deleteById(@PathVariable UUID id) {
        ProjectResponseDTO project = service.deleteById(id);
        return ResponseEntity.ok(project);
    }
}
