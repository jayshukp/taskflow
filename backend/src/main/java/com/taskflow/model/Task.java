package com.taskflow.model;

import java.time.Instant;
import java.util.UUID;

public class Task {

    private final UUID id;
    private final String name;
    private TaskStatus status;
    private final Instant createdAt;

    public Task(UUID id, String name, TaskStatus status, Instant createdAt) {
        this.id = id;
        this.name = name;
        this.status = status;
        this.createdAt = createdAt;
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

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
