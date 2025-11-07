package com.example.TaskManagementSystem.repositories;

import com.example.TaskManagementSystem.models.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProjectRepo extends JpaRepository<Project,Long> {
    Project findByProjectId(String projectId);
}
