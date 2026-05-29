package com.example.isl.test.task.management.serviceTest;


import com.example.isl.test.task.management.exception.TaskNotFoundException;
import com.example.isl.test.task.management.model.Task;
import com.example.isl.test.task.management.model.TaskStatus;
import com.example.isl.test.task.management.repositories.TaskManagementRepository;
import com.example.isl.test.task.management.service.TaskManagementServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TaskManagementServiceTest {

    @Mock
    private TaskManagementRepository repository;

    @InjectMocks
    private TaskManagementServiceImpl service;

    private Task task;

    @BeforeEach
    void setUp() {
        task = new Task(
                "Learn Spring Boot",
                "Complete unit testing",
                LocalDate.now().plusDays(5)
        );

        task.setId("1");
        task.setStatus(TaskStatus.PENDING);
    }

    @Test
    void shouldCreateTask() {

        when(repository.save(task)).thenReturn(task);

        Task savedTask = service.createTask(task);

        assertNotNull(savedTask);
        assertEquals("Learn Spring Boot", savedTask.getTitle());

        verify(repository, times(1)).save(task);
    }

    @Test
    void shouldReturnTaskById() {

        when(repository.findById("1")).thenReturn(Optional.of(task));

        Task foundTask = service.getTask("1");

        assertNotNull(foundTask);
        assertEquals("1", foundTask.getId());

        verify(repository, times(1)).findById("1");
    }

    @Test
    void shouldThrowExceptionWhenTaskNotFound() {

        when(repository.findById("1")).thenReturn(Optional.empty());

        assertThrows(TaskNotFoundException.class,
                () -> service.getTask("1"));

        verify(repository, times(1)).findById("1");
    }

    @Test
    void shouldReturnPaginatedTasks() {

        Pageable pageable =
                PageRequest.of(0, 5, Sort.by("dueDate").ascending());

        Page<Task> taskPage =
                new PageImpl<>(List.of(task));

        when(repository.findAll(pageable)).thenReturn(taskPage);

        Page<Task> result = service.getAllTasks(0, 5);

        assertEquals(1, result.getContent().size());

        verify(repository, times(1)).findAll(pageable);
    }

    @Test
    void shouldReturnTasksSortedByDueDate() {

        when(repository.findAllByOrderByDueDateAsc())
                .thenReturn(List.of(task));

        List<Task> tasks = service.getAllTasksSortedByDueDate();

        assertEquals(1, tasks.size());

        verify(repository, times(1))
                .findAllByOrderByDueDateAsc();
    }

    @Test
    void shouldReturnTasksByStatus() {

        Pageable pageable =
                PageRequest.of(0, 5, Sort.by("dueDate").ascending());

        Page<Task> taskPage =
                new PageImpl<>(List.of(task));

        when(repository.findByStatus(TaskStatus.PENDING, pageable))
                .thenReturn(taskPage);

        Page<Task> result =
                service.getTasksByStatus(TaskStatus.PENDING, 0, 5);

        assertEquals(1, result.getContent().size());

        verify(repository, times(1))
                .findByStatus(TaskStatus.PENDING, pageable);
    }

    @Test
    void shouldUpdateTask() {

        Task updatedTask = new Task(
                "Updated Title",
                "Updated Description",
                LocalDate.now().plusDays(10)
        );

        updatedTask.setStatus(TaskStatus.IN_PROGRESS);

        when(repository.findById("1"))
                .thenReturn(Optional.of(task));

        when(repository.save(any(Task.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Task result = service.updateTask("1", updatedTask);

        assertEquals("Updated Title", result.getTitle());
        assertEquals(TaskStatus.IN_PROGRESS, result.getStatus());

        verify(repository, times(1)).save(task);
    }

    @Test
    void shouldDeleteTask() {

        when(repository.findById("1"))
                .thenReturn(Optional.of(task));

        doNothing().when(repository).deleteById("1");

        service.deleteTask("1");

        verify(repository, times(1)).deleteById("1");
    }
}
