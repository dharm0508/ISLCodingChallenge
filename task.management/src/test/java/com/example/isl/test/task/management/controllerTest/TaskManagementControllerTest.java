package com.example.isl.test.task.management.controllerTest;

import com.example.isl.test.task.management.controller.TaskManagementController;
import com.example.isl.test.task.management.model.Task;
import com.example.isl.test.task.management.model.TaskRequestDTO;
import com.example.isl.test.task.management.model.TaskStatus;
import com.example.isl.test.task.management.service.TaskManagementService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskManagementControllerTest {

    @Mock
    private TaskManagementService taskService;

    @InjectMocks
    private TaskManagementController taskController;

    private Task task;

    @BeforeEach
    void setUp() {
        task = new Task(
                "Spring Boot Task",
                "Controller Testing",
                LocalDate.now().plusDays(5)
        );
        task.setId("1");
        task.setStatus(TaskStatus.PENDING);
    }

    @Test
    void shouldCreateTask() {
        // Arrange
        TaskRequestDTO dto = new TaskRequestDTO("Spring Boot Task", "Controller Testing", TaskStatus.PENDING, LocalDate.now().plusDays(5));
        when(taskService.createTask(any(Task.class))).thenReturn(task);

        // Act
        ResponseEntity<Task> response = taskController.createTask(dto);

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("1", response.getBody().getId());
        assertEquals("Spring Boot Task", response.getBody().getTitle());
        verify(taskService, times(1)).createTask(any(Task.class));
    }

    @Test
    void shouldGetTaskById() {
        // Arrange
        when(taskService.getTask("1")).thenReturn(task);

        // Act
        ResponseEntity<Task> response = taskController.getTask("1");

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("1", response.getBody().getId());
        assertEquals("Spring Boot Task", response.getBody().getTitle());
        verify(taskService, times(1)).getTask("1");
    }

    @Test
    void shouldReturnPaginatedTasks() {
        // Arrange
        Page<Task> taskPage = new PageImpl<>(List.of(task));
        when(taskService.getAllTasks(0, 5)).thenReturn(taskPage);

        // Act
        ResponseEntity<Page<Task>> response = taskController.getAllTasks(0, 5);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().getContent().size());
        assertEquals("1", response.getBody().getContent().get(0).getId());
        verify(taskService, times(1)).getAllTasks(0, 5);
    }

    @Test
    void shouldReturnAllTasksSorted() {
        // Arrange
        when(taskService.getAllTasksSortedByDueDate()).thenReturn(List.of(task));

        // Act
        ResponseEntity<List<Task>> response = taskController.getAllTasksSorted();

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().size());
        assertEquals("1", response.getBody().get(0).getId());
        verify(taskService, times(1)).getAllTasksSortedByDueDate();
    }

    @Test
    void shouldReturnTasksFilteredByStatus() {
        // Arrange
        Page<Task> taskPage = new PageImpl<>(List.of(task));
        when(taskService.getTasksByStatus(TaskStatus.PENDING, 0, 5)).thenReturn(taskPage);

        // Act
        ResponseEntity<Page<Task>> response = taskController.getTasksFilteredByStatus(TaskStatus.PENDING, 0, 5);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().getContent().size());
        assertEquals(TaskStatus.PENDING, response.getBody().getContent().get(0).getStatus());
        verify(taskService, times(1)).getTasksByStatus(TaskStatus.PENDING, 0, 5);
    }

    @Test
    void shouldUpdateTask() {
        TaskRequestDTO dto = new TaskRequestDTO("Updated Task", "Updated Description", TaskStatus.IN_PROGRESS, LocalDate.now().plusDays(10));

        Task updatedTask = new Task("Updated Task", "Updated Description", LocalDate.now().plusDays(10));
        updatedTask.setId("1");
        updatedTask.setStatus(TaskStatus.IN_PROGRESS);

        when(taskService.updateTask(eq("1"), any(Task.class))).thenReturn(updatedTask);

        // Act
        ResponseEntity<Task> response = taskController.updateTask("1", dto);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Updated Task", response.getBody().getTitle());
        assertEquals(TaskStatus.IN_PROGRESS, response.getBody().getStatus());
        verify(taskService, times(1)).updateTask(eq("1"), any(Task.class));
    }

    @Test
    void shouldDeleteTask() {
        // Arrange
        doNothing().when(taskService).deleteTask("1");

        // Act
        ResponseEntity<Void> response = taskController.deleteTask("1");

        // Assert
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(taskService, times(1)).deleteTask("1");
    }
}