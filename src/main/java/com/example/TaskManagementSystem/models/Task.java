package com.example.TaskManagementSystem.models;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "taskId")
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String taskId;
    private String taskName;
    private String status;
    private String priority;
    private LocalDate dueDate;
    @ManyToOne
    @JoinColumn(name="user_id")
    private Users assignedUsers;
    @ManyToOne
    @JoinColumn(name="project_id")
    private Project project;

    public Task(String taskId, String taskName, String status, String priority, LocalDate dueDate, Users assignedUsers, Project project) {
        this.taskId = taskId;
        this.taskName = taskName;
        this.status = status;
        this.priority = priority;
        this.dueDate = dueDate;
        this.assignedUsers = assignedUsers;
        this.project = project;
    }
}
