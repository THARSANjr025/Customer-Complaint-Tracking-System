package com.examly.springapp.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.User;
import com.examly.springapp.service.UserService;

@RestController
@RequestMapping("/api")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping("/users")
    public ResponseEntity<User> createUser(@RequestBody User u) {
        try {
            User user = service.creatUser(u);
            return ResponseEntity.status(201).body(user);
        } 
        catch (Exception e) 
        {
            return ResponseEntity.status(500).build();
        }
    }

    @PutMapping("/users/{userId}")
    public ResponseEntity<User> updateUser(@PathVariable Long userId, @RequestBody User user) {
        try {
            User updateUser = service.updateUser(userId, user);
            return ResponseEntity.status(HttpStatus.OK).body(updateUser);
        } 
        catch (RuntimeException e) 
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        } 
        catch (Exception e)
        {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        try {
            List<User> users = service.getAllUsers();
            return ResponseEntity.status(200).body(users);
        } 
        catch (RuntimeException e) 
        {
            return ResponseEntity.status(404).build();
        } 
        catch (Exception e) 
        {
            return ResponseEntity.status(500).build();
        }
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        try {
            User users = service.getUserById(id);
            return ResponseEntity.status(200).body(users);
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).build();
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }
    @GetMapping("/users/page/{offset}/{pageSize}")
    public ResponseEntity<Page<User>> getPaginatin(@PathVariable int offset,@PathVariable int pageSize)
    {
        try{
            Pageable pageable = PageRequest.of(offset, pageSize);
            Page<User> page = service.getPagination(pageable);
            return ResponseEntity.status(200).body(page);
        }
        catch(Exception e){
            return ResponseEntity.status(500).build();
        }
    }
    @GetMapping("/users/page/{offset}/{pageSize}/{field}")
    public ResponseEntity<Page<User>> getSortPaginatin(@PathVariable int offset,@PathVariable int pageSize,@PathVariable String field)
    {
        try{
            Sort sort = Sort.by(field).ascending();
            Pageable p = PageRequest.of(offset,pageSize,sort);
            Page<User> page = service.getSortedPage(p);
            return ResponseEntity.status(200).body(page);
        }
        catch(Exception e)
        {
            return ResponseEntity.status(500).build();
        }
    }
    @GetMapping("/users/email/{email}")
    public ResponseEntity<?> getUserById(@PathVariable String email)
    {
        try{
            User users = service.getUserByEmail(email);
            return ResponseEntity.status(200).body(users);
        }
        catch(RuntimeException e)
        {
            return ResponseEntity.status(404).body(e.getMessage());
        }
        catch(Exception e)
        {
            return ResponseEntity.status(500).build();
        }
    }
    @GetMapping("/users/role/{role}")
    public ResponseEntity<?> getUserByRole(@PathVariable String role)
    {
        try{
            List<User> users = service.getUserByRoles(role);
            return ResponseEntity.status(200).body(users);
        }
        catch(RuntimeException e)
        {
            return ResponseEntity.status(404).body(e.getMessage());
        }
        catch(Exception e)
        {
            return ResponseEntity.status(500).build();
        }
    }

}
