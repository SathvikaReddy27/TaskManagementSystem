package com.example.TaskManagementSystem.dto;

import lombok.Data;

import java.util.List;

@Data
public class ProjectResponseDto {
    private Long id;
    private String projectId;
    private String projectName;
    private String description;
    List<TaskResponseDto> tasks;
}
