package com.example.financetracker.controller;

import com.example.financetracker.entity.Categories;
import com.example.financetracker.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@CrossOrigin(origins = "http://localhost:5173")
public class CategoryControll {

    @Autowired
    private CategoryService categoryService;

    // GET all categories
    @GetMapping
    public List<Categories> getAllCategories() {
        return categoryService.getAllCategories();
    }

    // POST - create a new category
    @PostMapping
    public Categories createCategory(@RequestBody Categories category) {
        return categoryService.saveCategory(category);
    }

    // PUT - update a category by id
    @PutMapping("/{id}")
    public Categories updateCategory(@PathVariable Long id, @RequestBody Categories category) {
        return categoryService.updateCategory(id, category);
    }

    // DELETE - delete a category by id
    @DeleteMapping("/{id}")
    public String deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategory(id);
        return "Category deleted successfully";
    }
}