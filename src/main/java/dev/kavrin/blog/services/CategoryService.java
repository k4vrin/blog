package dev.kavrin.blog.services;

import dev.kavrin.blog.domain.entities.Category;

import java.util.List;

public interface CategoryService {

    List<Category> listCategories();
}
