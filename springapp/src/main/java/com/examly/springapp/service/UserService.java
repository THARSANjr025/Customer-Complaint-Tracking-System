package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepo;

@Service
public class UserService {
    
    private final UserRepo repo;

    public UserService(UserRepo repo) {
        this.repo = repo;
    }

    public User creatUser(User u) 
    {
        return repo.save(u);
    }

    public User updateUser(Long userId, User updateUser) {
        User existingUser = repo.findById(userId).orElseThrow(() -> new RuntimeException("User Not Found"));
        existingUser.setUsername(updateUser.getUsername());
        existingUser.setEmail(updateUser.getEmail());
        existingUser.setFullName(updateUser.getFullName());
        existingUser.setRole(updateUser.getRole());
        return repo.save(existingUser);
    }

    public List<User> getAllUsers()
     {
        List<User> user = repo.findAll();
        if (user.isEmpty()) {
            throw new RuntimeException("Not Found");
        }
        return user;
    }

    public User getUserById(Long id) 
    {
        Optional<User> u = repo.findById(id);
        if (!u.isPresent()) {
            throw new RuntimeException("Not Found");
        }
        return u.get();
    }
    public Page<User> getPagination(Pageable pageable)
    {
        return repo.findAll(pageable);
    }
    public Page<User> getSortedPage(Pageable pageable)
    {
        return repo.findAll(pageable);
    }
    public User getUserByEmail(String email)
    {
        return repo.findByEmail(email).orElseThrow(()-> new RuntimeException("User not found with email: "+email));
        
    }
    public List<User> getUserByRoles(String role)
    {
        List<User> user = repo.findByRole(role);
        if(user.isEmpty()){
            throw new RuntimeException("No users found with role: "+role);
        }
        return user;
    }

    
    }

