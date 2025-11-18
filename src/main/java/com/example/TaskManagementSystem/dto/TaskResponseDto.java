package com.example.TaskManagementSystem.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class TaskResponseDto {
    private Long id;
    private String taskId;
    private String taskName;
    private String status;
    private String priority;
    private LocalDate dueDate;
    private String employeeId;
    private String projectId;
}