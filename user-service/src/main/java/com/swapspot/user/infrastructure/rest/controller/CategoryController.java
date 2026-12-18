package com.swapspot.user.infrastructure.rest.controller;

import com.swapspot.user.application.usecases.CategoryGenericUC;
import com.swapspot.user.domain.model.dto.CategoryDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
    @Autowired
    private final CategoryGenericUC categoryGenService;

    public CategoryController(CategoryGenericUC categoryGenService) {
        this.categoryGenService = categoryGenService;
    }

    @GetMapping
    public ResponseEntity<List<CategoryDto>> getAllCategories(){
        return ResponseEntity.ok(categoryGenService.getAll());
    }
}
