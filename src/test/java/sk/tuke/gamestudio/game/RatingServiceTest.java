import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import sk.tuke.gamestudio.entity.Rating;
import sk.tuke.gamestudio.service.RatingService;
import sk.tuke.gamestudio.service.RatingServiceJDBCImpl;

import java.util.Date;

public class RatingServiceTest {
    private final RatingService ratingService;

    public RatingServiceTest() {
        ratingService = new RatingServiceJDBCImpl();
    }

    @Test
    public void setAndGetRatingTest() {
        Rating playerRating = new Rating("org/sudoku", "Jaro", 150, new Date());

        ratingService.setRating(playerRating);

        var rating = ratingService.getRating("org/sudoku", "Jaro");

        Assertions.assertEquals(playerRating.getRating(), rating);
    }

    @Test
    public void getAverageRatingTest() {
        Rating playerOneRating = new Rating("org/sudoku", "Jaro", 150, new Date());

        Rating playerTwoRating = new Rating("org/sudoku", "Katka", 100, new Date());

        ratingService.setRating(playerOneRating);

        ratingService.setRating(playerTwoRating);

        var averageRating = ratingService.getAverageRating("org/sudoku");

        Assertions.assertEquals(125, averageRating);
    }

    @Test
    public void resetTest() {
        ratingService.reset();

        var rating = ratingService.getRating("org/sudoku", "Jaro");

        Assertions.assertEquals(-1, rating);
    }
}
