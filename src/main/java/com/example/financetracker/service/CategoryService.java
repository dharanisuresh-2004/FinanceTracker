package com.example.financetracker.service;

import com.example.financetracker.entity.Categories;
import com.example.financetracker.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    // Get all categories
    public List<Categories> getAllCategories() {
        return categoryRepository.findAll();
    }

    // Save a new category
    public Categories saveCategory(Categories category) {
        return categoryRepository.save(category);
    }

    // Delete a category by id
    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);
    }

    // Update a category by id
    public Categories updateCategory(Long id, Categories updated) {
        Categories existing = categoryRepository.findById(id).orElse(null);

        if (existing != null) {
            existing.setName(updated.getName());
            existing.setType(updated.getType());
            return categoryRepository.save(existing);
        }

        return null;
    }
}