package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Category;
import com.examly.springapp.repository.CategoryRepo;

@Service
public class CategoryService {

    private final CategoryRepo repo;

    public CategoryService(CategoryRepo repo){
        this.repo=repo;
    }
    public  Category creaCategory(Category category)
    {
        return repo.save(category);
    }
    public Category updateCategory(Long id,Category cat)
    {
        Category existingCategory = repo.findById(id).orElseThrow(()-> new RuntimeException("NOT FOUND"));
        existingCategory.setCategoryName(cat.getCategoryName());
        existingCategory.setDescription(cat.getDescription());
        return repo.save(existingCategory);
        
    }
    public List<Category> getAllCategories()
    {
        List<Category> c =repo.findAll();
        if(c.isEmpty()){
            throw new RuntimeException("Not Found");
        }
        return c;
    }
    public Category getCategoryById(Long id)
    {
        Optional<Category> u = repo.findById(id);
        if(!u.isPresent())
        {
            throw new RuntimeException("Not Found");
        }
        return u.get();
    }

    
}
