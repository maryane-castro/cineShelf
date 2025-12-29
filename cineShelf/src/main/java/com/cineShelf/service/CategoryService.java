package com.cineShelf.service;

import com.cineShelf.entity.Category;
import com.cineShelf.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class CategoryService {

    private final CategoryRepository repository;

    public List<Category> findAll() {
        return repository.findAll();
    }

    public Category saveCategory(Category category) {
        return repository.save(category);
    }

    public Optional<Category> getByCategoryId(Long id) {
        return repository.findById(id);
    }

    public void deleteByCategoryId(Long id) {
        repository.deleteById(id);
    }
}
