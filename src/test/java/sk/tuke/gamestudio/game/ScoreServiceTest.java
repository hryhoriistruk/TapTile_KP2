import org.junit.Assert;
import org.junit.Test;
import org.taptile.core.entity.Score;
import org.taptile.core.services.ScoreService;
import org.taptile.core.services.ScoreServiceJDBC;

import java.util.Date;

public class ScoreServiceTest {
    private final ScoreService scoreService;

    public ScoreServiceTest() {
        scoreService = new ScoreServiceJDBC();
    }

    @Test
    public void reset() {
        scoreService.reset();

        Assert.assertEquals(0, scoreService.getTopScores("org/sudoku").size());
    }

    @Test
    public void addScore() {
        scoreService.reset();

        var date = new Date();

        scoreService.addScore(new Score("Jaro", "org/sudoku", 100, date));

        var scores = scoreService.getTopScores("org/sudoku");

        Assert.assertEquals(1, scores.size());

        Assert.assertEquals("org/sudoku", scores.get(0).getGame());

        Assert.assertEquals("Jaro", scores.get(0).getPlayer());

        Assert.assertEquals(100, scores.get(0).getPoints());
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

        Assert.assertEquals(3, scores.size());

        Assert.assertEquals("org/sudoku", scores.get(0).getGame());
        Assert.assertEquals("Katka", scores.get(0).getPlayer());
        Assert.assertEquals(150, scores.get(0).getPoints());

        Assert.assertEquals("org/sudoku", scores.get(1).getGame());
        Assert.assertEquals("Jaro", scores.get(1).getPlayer());
        Assert.assertEquals(120, scores.get(1).getPoints());

        Assert.assertEquals("org/sudoku", scores.get(2).getGame());
        Assert.assertEquals("Jaro", scores.get(2).getPlayer());
        Assert.assertEquals(100, scores.get(2).getPoints());
    }

}
