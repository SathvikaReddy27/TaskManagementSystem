package com.example.TaskManagementSystem.repositories;

import com.example.TaskManagementSystem.models.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<Users,Long> {

    Users findByEmployeeId(String username);
}
