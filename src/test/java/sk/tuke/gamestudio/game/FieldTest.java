import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import sk.tuke.gamestudio.game.Field;

import java.util.Random;

public class FieldTest {
    private final int rowCount;
    private final int colCount;
    private final int score;
    private final Random random;
    private final Field field;

    public FieldTest() {
        random = new Random();

        rowCount = random.nextInt(2, 10);

        colCount = rowCount;

        score = random.nextInt(25, 150);

        field = new Field(rowCount, colCount, score);
    }

    @Test
    public void getRowTest() {
        Assertions.assertTrue(field.getRowCount() < 10 && field.getRowCount() >= 2);
    }

    @Test
    public void getColTest() {
        Assertions.assertTrue(field.getColumnCount() < 10 && field.getColumnCount() >= 2);
    }

    @Test
    public void getScoreTest() {
        Assertions.assertTrue(field.getScore() < 150 && field.getScore() > 25);
    }
}
