package com.example.isl.test.task.management.service;

import com.example.isl.test.task.management.model.Task;
import com.example.isl.test.task.management.model.TaskStatus;
import org.springframework.data.domain.Page;

import java.util.List;

public interface TaskManagementService {

    Task createTask(Task task);

    Task getTask(String id);

    Page<Task> getAllTasks(int page, int size);

    List<Task> getAllTasksSortedByDueDate();

    Page<Task> getTasksByStatus(TaskStatus status, int page, int size);

    Task updateTask(String id, Task updatedData);

    void deleteTask(String id);
}