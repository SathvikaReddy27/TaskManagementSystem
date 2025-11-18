package com.example.TaskManagementSystem.dto;

import lombok.Data;

import java.util.List;

@Data
public class UserResponseDto {
    private Long id;
    private String employeeId;
    private String name;
    private String email;
    private String role;
    private List<TaskResponseDto> tasks;
}
