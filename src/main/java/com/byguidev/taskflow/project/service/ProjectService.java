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
public class ProjectService {
    private final ProjectRepository projectRepository;
    private final TaskRepository taskRepository;

    public ProjectResponseDTO findById(UUID id) {
        ProjectModel project = findProject(id);
        return new ProjectResponseDTO(project);
    }

    public Page<ProjectResponseDTO> findAll(Pageable pageable) {
        return projectRepository.findAll(pageable).map(ProjectResponseDTO::new);
    }

    public Page<TaskResponseDTO> findAllTasks(TaskFilterRequestDTO filters, Pageable pageable, UUID id) {
        Specification<TaskModel> spec = TaskFilterSpecification.applyFilter(filters, id);
        return taskRepository.findAll(spec, pageable).map(TaskResponseDTO::new);
    }

    public ProjectResponseDTO create(ProjectRequestDTO projectDto) {
        ProjectModel project = projectRepository.save(new ProjectModel(projectDto));
        return new ProjectResponseDTO(project);
    }

    public TaskResponseDTO createTask(TaskRequestDTO taskDto, UUID projectId) {
        ProjectModel project = findProject(projectId);
                TaskModel task = new TaskModel(taskDto, project);
        if (task.getStatus() == null) task.setStatus(Status.TODO);
        if (task.getPriority() == null) task.setPriority(Priority.MEDIUM);
        return new TaskResponseDTO(taskRepository.save(task));
    }

    public ProjectResponseDTO updateById(UUID id, ProjectRequestDTO projectDto) {
        ProjectModel project = findProject(id);
        project.setName(projectDto.name());
        project.setDescription(projectDto.description());
        return new ProjectResponseDTO(projectRepository.save(project));
    }

    public ProjectResponseDTO deleteById(UUID id) {
        ProjectModel project = findProject(id);
        projectRepository.deleteById(id);
        return new ProjectResponseDTO(project);
    }

    protected ProjectModel findProject(UUID id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Projeto não encontrado"
                ));
    }
}
