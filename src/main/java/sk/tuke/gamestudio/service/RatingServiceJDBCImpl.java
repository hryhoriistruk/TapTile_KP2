package sk.tuke.gamestudio.service;

import sk.tuke.gamestudio.dto.request.RatingRequest;
import sk.tuke.gamestudio.dto.response.RatingResponse;
import sk.tuke.gamestudio.entity.Rating;
import sk.tuke.gamestudio.game.exceptions.RatingException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class RatingServiceJDBCImpl extends AbstractServiceJDBC implements RatingService {
    public static final String SELECT_ALL_RATINGS = "SELECT game, player, rating, rated_on FROM rating WHERE game = ? ORDER BY rating DESC LIMIT 10";
    public static final String DELETE_ALL_RATINGS = "DELETE FROM rating";
    public static final String SET_RATING = "INSERT INTO rating (game, player, rating, rated_on) VALUES (?, ?, ?, ?) ON CONFLICT (game, player) DO UPDATE SET rating = EXCLUDED.rating, rated_on = EXCLUDED.rated_on";
    public static final String GET_RATING = "SELECT rating FROM rating WHERE game = ? AND player = ?";

    @Override
    public void setRating(Rating rating) throws RatingException {
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(SET_RATING)) {
            statement.setString(1, rating.getGame());

            statement.setString(2, rating.getPlayer());

            statement.setInt(3, rating.getRating());

            statement.setTimestamp(4, new Timestamp(rating.getRating()));

            statement.executeUpdate();
        } catch (Exception e) {
            throw new RatingException("Problem setting rating", e);
        }
    }

    @Override
    public int getRating(String game, String player) throws RatingException {
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(GET_RATING)) {

            statement.setString(1, game);

            statement.setString(2, player);

            ResultSet rs = statement.executeQuery();

            if (rs.next()) {
                return rs.getInt("rating");
            }

            return -1;

        } catch (Exception e) {
            throw new RatingException("Problem getting rating", e);
        }
    }

    @Override
    public int getAverageRating(String game) throws RatingException {
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_ALL_RATINGS)) {

            statement.setString(1, game);

            ResultSet rs = statement.executeQuery();

            List<Rating> ratings = new ArrayList<>();

            while (rs.next()) {
                ratings.add(new Rating(rs.getString(1), rs.getString(2),
                        rs.getInt(3), rs.getTime(4)));
            }

            return (int) ratings
                    .stream()
                    .mapToInt(Rating::getRating)
                    .average()
                    .orElse(-1);

        } catch (Exception e) {
            throw new RatingException("Problem getting rating", e);
        }
    }

    @Override
    public void reset() throws RatingException {
        try (Connection connection = getConnection();
            PreparedStatement statement = connection.prepareStatement(DELETE_ALL_RATINGS)) {

            statement.executeUpdate();
        } catch (Exception e) {
            throw new RatingException("Problem resetting rating", e);
        }
    }

    @Override
    public RatingResponse createRating(RatingRequest request) {
        Rating rating = new Rating(request.game(), request.player(), request.rating(), new java.util.Date());
        try {
            setRating(rating);
            return new RatingResponse(rating.getId(), rating.getGame(), rating.getPlayer(), rating.getRating(), rating.getRatedOn());
        } catch (RatingException e) {
            return null;
        }
    }

    @Override
    public RatingResponse findRatingById(long id) {
        return null;
    }

    @Override
    public List<RatingResponse> findRatingsByGame(String game) {
        return new ArrayList<>();
    }

    @Override
    public List<RatingResponse> findAll() {
        return new ArrayList<>();
    }

    @Override
    public RatingResponse updateRating(long id, RatingRequest request) {
        return null;
    }

    @Override
    public void deleteRatingById(long id) {
    }

    @Override
    public RatingResponse saveRating(RatingRequest request) {
        return createRating(request);
    }

    @Override
    public RatingResponse findRatingByGameAndPlayer(String game, String player) {
        try {
            int rating = getRating(game, player);
            if (rating == -1) {
                return null;
            }
            return new RatingResponse(null, game, player, rating, new java.util.Date());
        } catch (RatingException e) {
            return null;
        }
    }

    @Override
    public Double getAverageRatingByGame(String game) {
        try {
            int avgRating = getAverageRating(game);
            return avgRating == -1 ? null : (double) avgRating;
        } catch (RatingException e) {
            return null;
        }
    }

    @Override
    public List<RatingResponse> findAllRatings() {
        return findAll();
    }
}
