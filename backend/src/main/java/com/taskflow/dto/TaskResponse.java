package com.taskflow.dto;

import com.taskflow.model.Task;
import com.taskflow.model.TaskStatus;

import java.time.Instant;
import java.util.UUID;

public class TaskResponse {

    private final UUID id;
    private final String name;
    private final TaskStatus status;
    private final Instant createdAt;

    public TaskResponse(UUID id, String name, TaskStatus status, Instant createdAt) {
        this.id = id;
        this.name = name;
        this.status = status;
        this.createdAt = createdAt;
    }

    public static TaskResponse from(Task task) {
        return new TaskResponse(
                task.getId(),
                task.getName(),
                task.getStatus(),
                task.getCreatedAt()
        );
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
