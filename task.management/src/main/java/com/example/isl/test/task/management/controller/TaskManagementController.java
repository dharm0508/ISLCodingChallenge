package com.example.isl.test.task.management.controller;

import com.example.isl.test.task.management.model.Task;
import com.example.isl.test.task.management.model.TaskRequestDTO;
import com.example.isl.test.task.management.model.TaskStatus;
import com.example.isl.test.task.management.service.TaskManagementService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskManagementController {

    private final TaskManagementService taskService;

    public TaskManagementController(TaskManagementService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public ResponseEntity<Task> createTask(@Valid @RequestBody TaskRequestDTO dto) {
        Task task = new Task(dto.title(), dto.description(), dto.dueDate());
        return new ResponseEntity<>(taskService.createTask(task), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getTask(@PathVariable String id) {
        return ResponseEntity.ok(taskService.getTask(id));
    }

    @GetMapping(params = {"page", "size"})
    public ResponseEntity<Page<Task>> getAllTasks(
            @RequestParam int page,
            @RequestParam int size) {

        return ResponseEntity.ok(taskService.getAllTasks(page, size));
    }

    @GetMapping
    public ResponseEntity<List<Task>> getAllTasksSorted() {
        return ResponseEntity.ok(taskService.getAllTasksSortedByDueDate());
    }

    @GetMapping(params = {"status", "page", "size"})
    public ResponseEntity<Page<Task>> getTasksFilteredByStatus(
            @RequestParam TaskStatus status,
            @RequestParam int page,
            @RequestParam int size) {

        return ResponseEntity.ok(taskService.getTasksByStatus(status, page, size));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(@PathVariable String id, @RequestBody TaskRequestDTO dto) {
        Task updateData = new Task(dto.title(), dto.description(), dto.dueDate());
        if (dto.status() != null) updateData.setStatus(dto.status());

        return ResponseEntity.ok(taskService.updateTask(id, updateData));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable String id) {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }
}