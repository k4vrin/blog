package dev.kavrin.blog.controllers;

import dev.kavrin.blog.domain.dtos.PostDto;
import dev.kavrin.blog.mappers.PostMapper;
import dev.kavrin.blog.services.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;
    private final PostMapper postMapper;

    @GetMapping
    public ResponseEntity<List<PostDto>> getAllPosts(
            @RequestParam(required = false) UUID categoryId,
            @RequestParam(required = false) UUID tagId,
            @RequestParam(defaultValue = "createdAt,desc") String sort
    ) {
        List<PostDto> posts = postService.getAllPosts(categoryId, tagId, sort)
                .stream()
                .map(postMapper::toDto)
                .toList();

        return ResponseEntity.ok(posts);
    }



}
