package sk.tuke.gamestudio.mapper;

import sk.tuke.gamestudio.dto.request.CommentRequest;
import sk.tuke.gamestudio.dto.response.CommentResponse;
import sk.tuke.gamestudio.entity.Comment;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CommentMapper {
    Comment fromRequest(CommentRequest commentRequest);

    CommentResponse toResponse(Comment comment);
}
