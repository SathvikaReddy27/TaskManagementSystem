package com.example.TaskManagementSystem.models;

import jakarta.persistence.*;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Users {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Employee Id is required")
    private String employeeId;
    @NotBlank(message = "Please enter your Name")
    private String name;
    @NotBlank(message = "Please enter your email")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Password cannot be blank")
    @Pattern(regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[@$!%*?&])[A-Za-z0-9@$!%*?&]{8,}$",
            message = "Password must contain at least one uppercase letter, one lowercase letter," +
                    "one number, and one special character")
    private String password;
    @Enumerated(EnumType.STRING)
    @NotNull(message = "Please enter your role")
    private Role role;

    @OneToMany(mappedBy = "assignedUsers",cascade = CascadeType.ALL)
    private List<Task> tasks;
}
