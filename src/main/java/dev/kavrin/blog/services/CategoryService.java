package dev.kavrin.blog.services;

import dev.kavrin.blog.domain.dtos.CreateCategoryRequest;
import dev.kavrin.blog.domain.entities.Category;

import java.util.List;
import java.util.UUID;

public interface CategoryService {

    List<Category> listCategories();
    Category createCategory(Category category);
    void deleteCategory(UUID id);
    Category getCategoryById(UUID id);
}
