package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Category;
import com.examly.springapp.service.CategoryService;

@RestController
@RequestMapping("/api")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService){
        this.categoryService = categoryService;
    }
    @PostMapping("/categories")
    public ResponseEntity<Category> createCategory(@RequestBody Category u)
    {
        try{
            Category cat = categoryService.creaCategory(u);
            return ResponseEntity.status(201).body(cat);
        }
        catch(Exception e)
        {
            return ResponseEntity.status(500).build();
        }
    }
    @PutMapping("/categories/{id}")
    public ResponseEntity<Category> updateCategory(@PathVariable Long id,@RequestBody Category c)
    {
        try{
            Category updatecCategory = categoryService.updateCategory(id, c);
            return ResponseEntity.status(HttpStatus.OK).body(updatecCategory);
        }
        catch(RuntimeException e)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    @GetMapping("/categories")
    public ResponseEntity<List<Category>> getAllCategory()
    {
        try{
             List<Category> categories = categoryService.getAllCategories();
             return ResponseEntity.status(200).body(categories);
        }
        catch(RuntimeException e){
            return ResponseEntity.status(404).build();
        }
        catch(Exception e)
        {
            return ResponseEntity.status(500).build();
        }
    }
    @GetMapping("/categories/{id}")
    public ResponseEntity<Category> getCategoryById(@PathVariable Long id)
    {
        try{
            Category category = categoryService.getCategoryById(id);
            return ResponseEntity.status(200).body(category);
        }
        catch(RuntimeException e)
        {
            return ResponseEntity.status(404).build();
        }
        catch(Exception e)
        {
            return ResponseEntity.status(500).build();
        }
    } 
}