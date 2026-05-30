package sk.tuke.gamestudio.service;

import sk.tuke.gamestudio.dto.request.RatingRequest;
import sk.tuke.gamestudio.dto.response.RatingResponse;
import sk.tuke.gamestudio.entity.Rating;
import sk.tuke.gamestudio.game.exceptions.RatingException;

import java.util.List;

public interface RatingService {
    void setRating(Rating rating) throws RatingException;
    int getAverageRating(String game) throws RatingException;
    int getRating(String game, String player) throws RatingException;
    void reset() throws RatingException;
    RatingResponse createRating(RatingRequest request);
    RatingResponse findRatingById(long id);
    List<RatingResponse> findRatingsByGame(String game);
    List<RatingResponse> findAll();
    RatingResponse updateRating(long id, RatingRequest request);
    void deleteRatingById(long id);
    RatingResponse saveRating(RatingRequest request);
    RatingResponse findRatingByGameAndPlayer(String game, String player);
    Double getAverageRatingByGame(String game);
    List<RatingResponse> findAllRatings();
}
