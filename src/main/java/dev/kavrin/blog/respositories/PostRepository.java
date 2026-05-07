package dev.kavrin.blog.respositories;

import dev.kavrin.blog.domain.PostStatus;
import dev.kavrin.blog.domain.entities.Category;
import dev.kavrin.blog.domain.entities.Post;
import dev.kavrin.blog.domain.entities.Tag;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface PostRepository extends JpaRepository<Post, UUID> {
    List<Post> findAllByStatusAndCategoryAndTagsContaining(PostStatus status, Category category, Tag tag, Sort sort);

    List<Post> findAllByStatusAndCategory(PostStatus status, Category category, Sort sort);

    List<Post> findAllByStatusAndTags(PostStatus status, Tag tag, Sort sort);

    List<Post> findAllByStatus(PostStatus status, Sort sort);
}
