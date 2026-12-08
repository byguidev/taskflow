package com.byguidev.taskflow.project.specification;

import com.byguidev.taskflow.project.dto.TaskFilterRequestDTO;
import com.byguidev.taskflow.project.model.TaskModel;
import com.byguidev.taskflow.project.model.constant.Priority;
import com.byguidev.taskflow.project.model.constant.Status;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.util.UUID;

public class TaskFilterSpecification {
    public static Specification<TaskModel> applyFilter(TaskFilterRequestDTO filters, UUID projectId) {
        return Specification.allOf(
                statusEquals(filters.status()),
                priorityEquals(filters.priority()),
                dueBeforeThan(filters.dueBefore()),
                projectIdEquals(projectId)
        );
    }

    private static Specification<TaskModel> statusEquals(Status status) {
        return status == null ? Specification.unrestricted() : (root, query, cb) -> cb.equal(root.get("status"), status);
    }

    private static Specification<TaskModel> priorityEquals(Priority priority) {
        return priority == null ? Specification.unrestricted() : (root, query, cb) -> cb.equal(root.get("priority"), priority);
    }

    private static Specification<TaskModel> dueBeforeThan(LocalDate date) {
        return date == null ? Specification.unrestricted() : (root, query, cb) -> cb.lessThan(root.get("dueDate"), date);
    }

    private static Specification<TaskModel> projectIdEquals(UUID projectId) {
        return projectId == null ? Specification.unrestricted() : (root, query, cb) -> cb.equal(root.get("project").get("id"), projectId);
    }
}
