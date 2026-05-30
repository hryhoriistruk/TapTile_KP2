package sk.tuke.gamestudio.service;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sk.tuke.gamestudio.dto.request.CommentRequest;
import sk.tuke.gamestudio.dto.response.CommentResponse;
import sk.tuke.gamestudio.entity.Comment;
import sk.tuke.gamestudio.repository.CommentJpaRepository;

import java.util.Date;
import java.util.List;

@Service
@Primary
@RequiredArgsConstructor
public class CommentServiceJPA implements CommentService {
    private final CommentJpaRepository commentJpaRepository;

    @Override
    @Transactional
    public void addComment(Comment comment) {
        commentJpaRepository.save(comment);
    }

    @Override
    public List<Comment> getComments(String game) {
        return commentJpaRepository.findCommentsByGame(game);
    }

    @Override
    @Transactional
    public void reset() {
        commentJpaRepository.deleteAll();
    }

    @Override
    @Transactional
    public CommentResponse createComment(CommentRequest request) {
        Comment comment = new Comment(request.game(), request.player(), request.comment(), new Date());
        Comment savedComment = commentJpaRepository.save(comment);
        return new CommentResponse(savedComment.getId(), savedComment.getGame(), savedComment.getPlayer(), savedComment.getComment(), savedComment.getDatedOn());
    }

    @Override
    public CommentResponse findCommentById(long id) {
        Comment comment = commentJpaRepository.findById(id).orElse(null);
        if (comment == null) return null;
        return new CommentResponse(comment.getId(), comment.getGame(), comment.getPlayer(), comment.getComment(), comment.getDatedOn());
    }

    @Override
    public List<CommentResponse> findAllComments() {
        List<Comment> comments = commentJpaRepository.findAll();
        return comments.stream()
                .map(c -> new CommentResponse(c.getId(), c.getGame(), c.getPlayer(), c.getComment(), c.getDatedOn()))
                .toList();
    }

    @Override
    public List<CommentResponse> findCommentsByGame(String game) {
        List<Comment> comments = commentJpaRepository.findCommentsByGame(game);
        return comments.stream()
                .map(c -> new CommentResponse(c.getId(), c.getGame(), c.getPlayer(), c.getComment(), c.getDatedOn()))
                .toList();
    }

    @Override
    @Transactional
    public void deleteCommentById(long id) {
        commentJpaRepository.deleteById(id);
    }
}
