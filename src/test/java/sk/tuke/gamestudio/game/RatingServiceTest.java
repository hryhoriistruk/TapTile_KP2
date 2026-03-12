import org.junit.Assert;
import org.junit.Test;
import org.taptile.core.entity.Rating;
import org.taptile.core.services.RatingService;
import org.taptile.core.services.RatingServiceJDBC;

import java.util.Date;

public class RatingServiceTest {
    private final RatingService ratingService;

    public RatingServiceTest() {
        ratingService = new RatingServiceJDBC();
    }

    @Test
    public void setAndGetRatingTest() {
        Rating playerRating = new Rating("org/sudoku", "Jaro", 150, new Date());

        ratingService.setRating(playerRating);

        var rating = ratingService.getRating("org/sudoku", "Jaro");

        Assert.assertEquals(playerRating.getRating(), rating);
    }

    @Test
    public void getAverageRatingTest() {
        Rating playerOneRating = new Rating("org/sudoku", "Jaro", 150, new Date());

        Rating playerTwoRating = new Rating("org/sudoku", "Katka", 100, new Date());

        ratingService.setRating(playerOneRating);

        ratingService.setRating(playerTwoRating);

        var averageRating = ratingService.getAverageRating("org/sudoku");

        Assert.assertEquals(125, averageRating);
    }

    @Test
    public void resetTest() {
        ratingService.reset();

        var rating = ratingService.getRating("org/sudoku", "Jaro");

        Assert.assertEquals(-1, rating);
    }
}
