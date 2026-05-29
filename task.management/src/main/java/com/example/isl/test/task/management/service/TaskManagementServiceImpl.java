package com.example.isl.test.task.management.service;

import com.example.isl.test.task.management.exception.TaskNotFoundException;
import com.example.isl.test.task.management.model.Task;
import com.example.isl.test.task.management.model.TaskStatus;
import com.example.isl.test.task.management.repositories.TaskManagementRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskManagementServiceImpl implements TaskManagementService {

    private final TaskManagementRepository repository;

    public TaskManagementServiceImpl(TaskManagementRepository repository) {
        this.repository = repository;
    }

    @Override
    public Task createTask(Task task) {
        return repository.save(task);
    }

    @Override
    public Task getTask(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
    }

    @Override
    public Page<Task> getAllTasks(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("dueDate").ascending());
        return repository.findAll(pageable);
    }

    @Override
    public List<Task> getAllTasksSortedByDueDate() {
        return repository.findAllByOrderByDueDateAsc();
    }

    @Override
    public Page<Task> getTasksByStatus(TaskStatus status, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("dueDate").ascending());
        return repository.findByStatus(status, pageable);
    }
    @Override
    public Task updateTask(String id, Task updatedData) {
        Task existingTask = getTask(id);

        if (updatedData.getTitle() != null) existingTask.setTitle(updatedData.getTitle());
        if (updatedData.getDescription() != null) existingTask.setDescription(updatedData.getDescription());
        if (updatedData.getStatus() != null) existingTask.setStatus(updatedData.getStatus());
        if (updatedData.getDueDate() != null) existingTask.setDueDate(updatedData.getDueDate());

        return repository.save(existingTask);
    }

    @Override
    public void deleteTask(String id) {
        Task task = getTask(id); // Ensures it exists before deleting
        repository.deleteById(task.getId());
    }
}