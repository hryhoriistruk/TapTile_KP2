package org.taptile.core.services;

import org.taptile.core.entity.Comment;
import org.taptile.core.exceptions.CommentException;

import java.util.List;

public interface CommentService {
    void addComment(Comment comment) throws CommentException;
    List<Comment> getComments(String game) throws CommentException;
    void reset() throws CommentException;
}
