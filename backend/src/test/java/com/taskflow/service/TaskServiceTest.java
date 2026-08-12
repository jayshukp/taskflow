package com.taskflow.service;

import com.taskflow.model.Task;
import com.taskflow.model.TaskStatus;
import com.taskflow.repository.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TaskServiceTest {

    private TaskService taskService;

    @BeforeEach
    void setUp() {
        taskService = new TaskService(new TaskRepository());
    }

    @Test
    void create_setsPendingStatusAndPersistsTask() {
        Task task = taskService.create("Write docs");

        assertNotNull(task.getId());
        assertEquals("Write docs", task.getName());
        assertEquals(TaskStatus.PENDING, task.getStatus());
        assertNotNull(task.getCreatedAt());
        assertEquals(1, taskService.findAll().size());
    }

    @Test
    void findById_returnsExistingTask() {
        Task created = taskService.create("Review PR");

        Task found = taskService.findById(created.getId());

        assertEquals(created.getId(), found.getId());
        assertEquals("Review PR", found.getName());
    }

    @Test
    void findById_throwsWhenMissing() {
        UUID missingId = UUID.randomUUID();

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> taskService.findById(missingId)
        );

        assertEquals(404, exception.getStatusCode().value());
    }

    @Test
    void updateStatus_changesTaskStatus() {
        Task created = taskService.create("Deploy app");

        Task updated = taskService.updateStatus(created.getId(), TaskStatus.RUNNING);

        assertEquals(TaskStatus.RUNNING, updated.getStatus());
        assertEquals(TaskStatus.RUNNING, taskService.findById(created.getId()).getStatus());
    }

    @Test
    void findAll_returnsAllCreatedTasks() {
        taskService.create("Task A");
        taskService.create("Task B");

        List<Task> tasks = taskService.findAll();

        assertEquals(2, tasks.size());
        assertTrue(tasks.stream().anyMatch(task -> task.getName().equals("Task A")));
        assertTrue(tasks.stream().anyMatch(task -> task.getName().equals("Task B")));
    }
}
