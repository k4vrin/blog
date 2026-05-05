package dev.kavrin.blog.services.impl;

import dev.kavrin.blog.domain.entities.Category;
import dev.kavrin.blog.respositories.CategoryRepository;
import dev.kavrin.blog.services.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    public List<Category> listCategories() {
        return categoryRepository.findAll();
    }


}
