package com.example.TaskManagementSystem.controllers;

import com.example.TaskManagementSystem.models.Role;
import com.example.TaskManagementSystem.models.Users;
import com.example.TaskManagementSystem.repositories.UserRepo;
import com.example.TaskManagementSystem.services.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;
    @Autowired
    private UserRepo userRepo;

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@Valid @RequestBody Users users) throws NoSuchFieldException {
        try{
            userService.registerUser(users);
            return new ResponseEntity<>("User Registered!!", HttpStatus.OK);
        }catch (Exception e){
            e.printStackTrace();
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id){
        Users user = userService.getUserById(id);
        if(user!=null){
            userService.deleteUser(id);
            return new ResponseEntity<>("Deleted User",HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateUser(@PathVariable Long id,
                                             @RequestBody Users updatedUser,
                                             Authentication authentication){
        Users targetUser = userService.getUserById(id);
        String loggedInUserId = authentication.getName();
        Users loggedInUser = userRepo.findByEmployeeId(loggedInUserId);
        if(loggedInUser.getRole().equals(Role.EMPLOYEE) && !loggedInUser.getEmployeeId().equals(targetUser.getEmployeeId())){
            System.out.println(loggedInUser.getEmployeeId());
            return new ResponseEntity<>("Access Denied: Employees can only update their own details",HttpStatus.FORBIDDEN);
        }
        userService.updateUser(id,updatedUser);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<Users>> getUsers(){
        return new ResponseEntity<>(userService.getUsers(),HttpStatus.OK);
    }
}
