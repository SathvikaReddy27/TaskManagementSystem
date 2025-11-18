package com.example.TaskManagementSystem.services;

import com.example.TaskManagementSystem.dto.UserMapper;
import com.example.TaskManagementSystem.dto.UserResponseDto;
import com.example.TaskManagementSystem.models.Role;
import com.example.TaskManagementSystem.models.Users;
import com.example.TaskManagementSystem.repositories.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private UserMapper userMapper;

    public void registerUser(Users users) {
        if(userRepo.findByEmployeeId(users.getEmployeeId()) != null){
            throw new RuntimeException("Employee Id already exists");
        }
        users.setPassword(passwordEncoder.encode(users.getPassword()));
        users.setRole(Role.valueOf(users.getRole().toString().toUpperCase()));
        userRepo.save(users);
    }

    public List<UserResponseDto> getUsers() {
        return userRepo.findAll().stream().map(
                users -> userMapper.userToDto(users)).toList();
//        return userRepo.findAll();
    }

    public Users getUserById(Long id) {
        return userRepo.findById(id).orElse(null);
    }

    public void deleteUser(Long id) {
        userRepo.deleteById(id);
    }

    public void updateUser(Long id,Users updatedUser) {
        Users existingUser = userRepo.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        if(updatedUser.getName()!=null) existingUser.setName(updatedUser.getName());
        if(updatedUser.getEmployeeId()!=null) existingUser.setEmployeeId(updatedUser.getEmployeeId());
        if(updatedUser.getEmail()!=null) existingUser.setEmail(updatedUser.getEmail());
        if(updatedUser.getRole()!=null) existingUser.setRole(updatedUser.getRole());
        if(updatedUser.getPassword()!=null) existingUser.setPassword(passwordEncoder
                .encode(updatedUser.getPassword()));
        userRepo.save(existingUser);
    }

}
