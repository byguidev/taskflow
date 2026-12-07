package com.byguidev.taskflow.project.model;

import com.byguidev.taskflow.project.dto.TaskRequestDTO;
import com.byguidev.taskflow.project.model.constant.Priority;
import com.byguidev.taskflow.project.model.constant.Status;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "tasks")
@Getter
@Setter
@NoArgsConstructor
public class TaskModel {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", nullable = false)
    private ProjectModel project;

    @Column(length = 120, nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Enumerated(value = EnumType.STRING)
    @Column(length = 20, nullable = false)
    private Status status;

    @Enumerated(value = EnumType.STRING)
    @Column(length = 10, nullable = false)
    private Priority priority;

    private LocalDate dueDate;

    @Column(nullable = false)
    @CreationTimestamp
    private OffsetDateTime createdAt;

    @UpdateTimestamp
    private OffsetDateTime updatedAt;

    public TaskModel(TaskRequestDTO taskDto, ProjectModel project) {
        this.project = project;
        this.title = taskDto.title();
        this.description = taskDto.description();
        this.status = taskDto.status();
        this.priority = taskDto.priority();
        this.dueDate = taskDto.dueDate();
    }
}