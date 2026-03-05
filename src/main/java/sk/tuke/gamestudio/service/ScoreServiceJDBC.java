package org.taptile.core.services;

import org.taptile.core.entity.Score;
import org.taptile.core.exceptions.ScoreException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ScoreServiceJDBC extends AbstractServiceJDBC implements ScoreService {
    public static final String SELECT_ALL_SCORES = "SELECT player, game, points, played_on FROM score WHERE game = ? ORDER BY points DESC LIMIT 10";
    public static final String DELETE_ALL_SCORES = "DELETE FROM score";
    public static final String INSERT_SCORE = "INSERT INTO score (player, game, points, played_on) VALUES (?, ?, ?, ?)";

    @Override
    public void addScore(Score score) {
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement statement = connection.prepareStatement(INSERT_SCORE)) {

            statement.setString(1, score.getPlayer());
            statement.setString(2, score.getGame());
            statement.setInt(3, score.getPoints());
            statement.setTimestamp(4, new Timestamp(score.getPlayedOn().getTime()));

            statement.executeUpdate();

        } catch (SQLException e) {
            throw new ScoreException("Problem inserting score", e);
        }
    }

    @Override
    public List<Score> getTopScores(String game) {
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement statement = connection.prepareStatement(SELECT_ALL_SCORES)) {

            statement.setString(1, game);

            ResultSet rs = statement.executeQuery();

            List<Score> scores = new ArrayList<>();

            while (rs.next()) {
                scores.add(new Score(rs.getString(1),
                        rs.getString(2), rs.getInt(3),
                        rs.getTimestamp(4)));
            }

            return scores;

        } catch (SQLException e) {
            throw new ScoreException("Problem selecting score", e);
        }
    }

    @Override
    public void reset() {
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement statement = connection.createStatement()) {

            statement.executeUpdate(DELETE_ALL_SCORES);
        } catch (SQLException e) {
            throw new ScoreException("Problem deleting score", e);
        }
    }
}
