package com.taskflow.repository;

import com.taskflow.model.Task;
import com.taskflow.model.TaskStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TaskRepositoryTest {

    private TaskRepository repository;

    @BeforeEach
    void setUp() {
        repository = new TaskRepository();
    }

    @Test
    void saveAndFindById_roundTripsTask() {
        UUID id = UUID.randomUUID();
        Task task = new Task(id, "Ship feature", TaskStatus.PENDING, Instant.parse("2026-01-01T00:00:00Z"));

        repository.save(task);

        Optional<Task> found = repository.findById(id);
        assertTrue(found.isPresent());
        assertEquals("Ship feature", found.get().getName());
        assertEquals(TaskStatus.PENDING, found.get().getStatus());
    }

    @Test
    void findAll_returnsSavedTasks() {
        repository.save(new Task(UUID.randomUUID(), "One", TaskStatus.PENDING, Instant.now()));
        repository.save(new Task(UUID.randomUUID(), "Two", TaskStatus.RUNNING, Instant.now()));

        assertEquals(2, repository.findAll().size());
    }
}
