package dev.kavrin.blog.services;


import dev.kavrin.blog.domain.entities.Post;

import java.util.List;
import java.util.UUID;

public interface PostService {
    List<Post> getAllPosts(UUID categoryId, UUID tagId, String sort);
}
