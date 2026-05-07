package dev.kavrin.blog.mappers;

import dev.kavrin.blog.domain.dtos.PostDto;
import dev.kavrin.blog.domain.entities.Post;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PostMapper {

    @Mapping(target = "category", source = "category")
    @Mapping(target = "author", source = "author")
    @Mapping(target = "tags", source = "tags")
    PostDto toDto(Post post);
}
