package com.example.taskflow.repository;                  // Puts this file in the repository package

import com.example.taskflow.model.Task;                         // Brings in your Task entity
import org.springframework.data.jpa.repository.JpaRepository;   // Database tools
import org.springframework.stereotype.Repository;
import java.util.List;

/*
 * Repository interface for Task entity operations.
 * Provides CRUD methods and custom queries for tasks.
 */

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByCompleted(boolean completed);
}

/*
 * Find all tasks by their completion status.
 * @param completed true for completed tasks, false for pending
 * @return list of tasks matching the status
 */