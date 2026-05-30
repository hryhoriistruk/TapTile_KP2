import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import sk.tuke.gamestudio.entity.Score;
import sk.tuke.gamestudio.service.ScoreService;
import sk.tuke.gamestudio.service.ScoreServiceJDBCImpl;

import java.util.Date;

public class ScoreServiceTest {
    private final ScoreService scoreService;

    public ScoreServiceTest() {
        scoreService = new ScoreServiceJDBCImpl();
    }

    @Test
    public void reset() {
        scoreService.reset();

        Assertions.assertEquals(0, scoreService.getTopScores("org/sudoku").size());
    }

    @Test
    public void addScore() {
        scoreService.reset();

        var date = new Date();

        scoreService.addScore(new Score("Jaro", "org/sudoku", 100, date));

        var scores = scoreService.getTopScores("org/sudoku");

        Assertions.assertEquals(1, scores.size());

        Assertions.assertEquals("org/sudoku", scores.get(0).getGame());

        Assertions.assertEquals("Jaro", scores.get(0).getPlayer());

        Assertions.assertEquals(100, scores.get(0).getPoints());
    }


    @Test
    public void getTopScores() {
        scoreService.reset();

        var date = new Date();
        scoreService.addScore(new Score("Jaro", "org/sudoku", 120, date));
        scoreService.addScore(new Score("Katka", "org/sudoku", 150, date));
        scoreService.addScore(new Score("Zuzka", "tiles", 180, date));
        scoreService.addScore(new Score("Jaro", "org/sudoku", 100, date));

        var scores = scoreService.getTopScores("org/sudoku");

        Assertions.assertEquals(3, scores.size());

        Assertions.assertEquals("org/sudoku", scores.get(0).getGame());
        Assertions.assertEquals("Katka", scores.get(0).getPlayer());
        Assertions.assertEquals(150, scores.get(0).getPoints());

        Assertions.assertEquals("org/sudoku", scores.get(1).getGame());
        Assertions.assertEquals("Jaro", scores.get(1).getPlayer());
        Assertions.assertEquals(120, scores.get(1).getPoints());

        Assertions.assertEquals("org/sudoku", scores.get(2).getGame());
        Assertions.assertEquals("Jaro", scores.get(2).getPlayer());
        Assertions.assertEquals(100, scores.get(2).getPoints());
    }

}
