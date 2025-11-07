package com.example.TaskManagementSystem.repositories;

import com.example.TaskManagementSystem.models.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepo extends JpaRepository<Task,Long> {
    Task findByTaskId(String taskId);
}
