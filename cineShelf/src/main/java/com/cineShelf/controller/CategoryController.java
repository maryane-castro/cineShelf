package com.cineShelf.controller;

import com.cineShelf.controller.request.CategoryRequest;
import com.cineShelf.controller.response.CategoryResponse;
import com.cineShelf.entity.Category;
import com.cineShelf.mapper.CategoryMapper;
import com.cineShelf.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cineShelf/category")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping()
    public ResponseEntity<List<CategoryResponse>> getAllCategory() {
        return ResponseEntity.ok(
                categoryService.findAll()
                        .stream()
                        .map(CategoryMapper::toCategoryResponse)
                        .toList()
        );
    }


    @PostMapping()
    public ResponseEntity<CategoryResponse> saveCategory(@RequestBody CategoryRequest request) {
        Category newCategory = CategoryMapper.toCategory(request);
        Category savedCategory = categoryService.saveCategory(newCategory);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        CategoryMapper.toCategoryResponse(savedCategory)
                );
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryResponse> getByCategoryId(@PathVariable("id") Long id) {
        return categoryService.getByCategoryId(id)
                .map(category -> ResponseEntity.ok()
                        .body(CategoryMapper.toCategoryResponse(category)))
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteByCategoryId(@PathVariable("id") Long id) {
        categoryService.deleteByCategoryId(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
