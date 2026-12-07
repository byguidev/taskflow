package com.byguidev.taskflow.project.repository;

import com.byguidev.taskflow.project.model.ProjectModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProjectRepository extends JpaRepository<ProjectModel, UUID> {
}
