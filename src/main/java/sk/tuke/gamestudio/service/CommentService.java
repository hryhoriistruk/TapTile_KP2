package sk.tuke.gamestudio.service;

import sk.tuke.gamestudio.dto.request.CommentRequest;
import sk.tuke.gamestudio.dto.response.CommentResponse;
import sk.tuke.gamestudio.entity.Comment;
import sk.tuke.gamestudio.game.exceptions.CommentException;

import java.util.List;

public interface CommentService {
    void addComment(Comment comment) throws CommentException;
    List<Comment> getComments(String game) throws CommentException;
    void reset() throws CommentException;
    CommentResponse createComment(CommentRequest request);
    CommentResponse findCommentById(long id);
    List<CommentResponse> findAllComments();
    List<CommentResponse> findCommentsByGame(String game);
    void deleteCommentById(long id);
}
