package dev.kavrin.blog.services.impl;

import dev.kavrin.blog.domain.PostStatus;
import dev.kavrin.blog.domain.entities.Category;
import dev.kavrin.blog.domain.entities.Post;
import dev.kavrin.blog.domain.entities.Tag;
import dev.kavrin.blog.respositories.PostRepository;
import dev.kavrin.blog.services.CategoryService;
import dev.kavrin.blog.services.PostService;
import dev.kavrin.blog.services.TagService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final CategoryService categoryService;
    private final TagService tagService;

    @Override
    @Transactional(readOnly = true)
    public List<Post> getAllPosts(UUID categoryId, UUID tagId, String sort) {
        Sort postSort = parseSort(sort);

        if (categoryId != null && tagId != null) {
            Category category = categoryService.getCategoryById(categoryId);
            Tag tag = tagService.getTagById(tagId);
            return postRepository.findAllByStatusAndCategoryAndTagsContaining(
                    PostStatus.PUBLISHED,
                    category,
                    tag,
                    postSort
            );

        }

        if (categoryId != null) {
            Category category = categoryService.getCategoryById(categoryId);
            return postRepository.findAllByStatusAndCategory(PostStatus.PUBLISHED, category, postSort);
        }

        if (tagId != null) {
            Tag tag = tagService.getTagById(tagId);
            return postRepository.findAllByStatusAndTags(PostStatus.PUBLISHED, tag, postSort);
        }

        return postRepository.findAllByStatus(PostStatus.PUBLISHED, postSort);
    }

    private Sort parseSort(String sort) {
        if (sort == null || sort.isBlank()) {
            return Sort.by(Sort.Direction.DESC, "createdAt");
        }

        String[] parts = sort.split(",", 2);
        String property = parts[0].trim();
        if (!Set.of("createdAt", "updatedAt", "title", "readingTime").contains(property)) {
            throw new IllegalArgumentException("Unsupported post sort field: " + property);
        }

        Sort.Direction direction = parts.length > 1
                ? Sort.Direction.fromString(parts[1].trim())
                : Sort.Direction.ASC;

        return Sort.by(direction, property);
    }


}
