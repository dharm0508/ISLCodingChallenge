package com.example.isl.test.task.management.repositories;

import com.example.isl.test.task.management.model.Task;
import com.example.isl.test.task.management.model.TaskStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskManagementRepository extends JpaRepository<Task, String> {

    List<Task> findAllByOrderByDueDateAsc();

    Page<Task> findAll(Pageable pageable);
    Page<Task> findByStatus(TaskStatus status, Pageable pageable);
}