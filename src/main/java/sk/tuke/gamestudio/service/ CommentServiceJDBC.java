package org.taptile.core.services;

import org.taptile.core.entity.Comment;
import org.taptile.core.exceptions.CommentException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class CommentServiceJDBC extends AbstractServiceJDBC implements CommentService {
    public static final String SELECT_ALL_COMMENTS = "SELECT player, game, comment, dated_on FROM comment WHERE game = ?";
    public static final String DELETE_ALL_COMMENTS = "DELETE FROM comment";
    public static final String INSERT_COMMENT = "INSERT INTO comment (player, game, comment, dated_on) VALUES (?, ?, ?, ?)";

    @Override
    public void addComment(Comment comment) throws CommentException {
        try  (Connection connection = getConnection();
              PreparedStatement statement = connection.prepareStatement(INSERT_COMMENT)) {

            statement.setString(1, comment.getPlayer());

            statement.setString(2, comment.getGame());

            statement.setString(3, comment.getComment());

            statement.setTimestamp(4, new Timestamp(comment.getDatedOn().getTime()));

            statement.executeUpdate();
        } catch (Exception e) {
            throw new CommentException("Problem inserting comment", e);
        }
    }

    @Override
    public List<Comment> getComments(String game) throws CommentException {
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_ALL_COMMENTS)) {

            statement.setString(1, game);

            ResultSet rs = statement.executeQuery();

            List<Comment> comments = new ArrayList<>();

            while (rs.next()) {
                comments.add(new Comment(rs.getString(1), rs.getString(2),
                        rs.getString(3), rs.getTimestamp(4)));
            }

            return comments;

        } catch (Exception e) {
            throw  new CommentException("Problem selecting comment", e);
        }

    }

    @Override
    public void reset() throws CommentException {
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(DELETE_ALL_COMMENTS)) {

            statement.executeUpdate();
        } catch (Exception e) {
            throw  new CommentException("Problem deleting score", e);
        }
    }
}
