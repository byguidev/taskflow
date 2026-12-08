package com.byguidev.taskflow.project.service;

import com.byguidev.taskflow.project.dto.*;
import com.byguidev.taskflow.project.model.ProjectModel;
import com.byguidev.taskflow.project.model.TaskModel;
import com.byguidev.taskflow.project.model.constant.Priority;
import com.byguidev.taskflow.project.model.constant.Status;
import com.byguidev.taskflow.project.repository.ProjectRepository;
import com.byguidev.taskflow.project.repository.TaskRepository;
import com.byguidev.taskflow.project.specification.TaskFilterSpecification;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@Service
@AllArgsConstructor
public class TaskService {
    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;

    public TaskResponseDTO findById(UUID id) {
        TaskModel task = findTask(id);
        return new TaskResponseDTO(task);
    }

    public TaskResponseDTO updateById(TaskRequestDTO taskDto, UUID id) {
        TaskModel task = findTask(id);
        task.setTitle(taskDto.title());
        task.setDescription(taskDto.description());
        task.setStatus(taskDto.status());
        task.setPriority(taskDto.priority());
        task.setDueDate(taskDto.dueDate());
        return new TaskResponseDTO(taskRepository.save(task));
    }

    public TaskStatusResponseDTO updateStatusById (UUID id, TaskStatusRequestDTO statusDto) {
        TaskModel task = findTask(id);
        task.setStatus(statusDto.status());
        return new TaskStatusResponseDTO(task);
    }

    public TaskResponseDTO deleteById(UUID id) {
        TaskModel task = findTask(id);
        taskRepository.deleteById(id);
        return new TaskResponseDTO(task);
    }

    protected TaskModel findTask(UUID id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Tarefa não encontrada"
                ));
    }
}