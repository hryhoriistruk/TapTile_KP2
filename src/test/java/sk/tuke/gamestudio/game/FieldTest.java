import org.junit.Assert;
import org.junit.Test;
import org.taptile.core.Field;

import java.util.Random;

public class FieldTest {
    private final int rowCount;
    private final int colCount;
    private final int score;
    private final Random random;
    private final Field field;

    private char[][] generateLevelTiles() {
        char[][] levelTiles = new char[rowCount][colCount];

        for (int i = 0; i < rowCount; i++) {
            for (int j = 0; j < colCount; j++) {
                int flag = random.nextInt(10);

                if (flag % 2 == 0) {
                    levelTiles[i][j] = 'B';
                } else {
                    levelTiles[i][j] = 'F';
                }
            }
        }

        return levelTiles;
    }

    public FieldTest() {
        random = new Random();

        rowCount = random.nextInt(2, 10);

        colCount = rowCount;

        score = random.nextInt(25, 150);

        field = new Field(rowCount, colCount, generateLevelTiles(), score);
    }

    @Test
    public void getRowTest() {
        Assert.assertTrue(field.getRowCount() < 10 && field.getRowCount() >= 2);
    }

    @Test
    public void getColTest() {
        Assert.assertTrue(field.getColumnCount() < 10 && field.getColumnCount() >= 2);
    }

    @Test
    public void getScoreTest() {
        Assert.assertTrue(field.getScore() < 150 && field.getScore() > 25);
    }
}
