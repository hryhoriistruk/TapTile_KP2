import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import sk.tuke.gamestudio.game.Tile;
import sk.tuke.gamestudio.game.TileState;

import java.util.Random;

public class TileTest {
    private static final Random RANDOM = new Random();
    private Tile tile;

    private static final char generateSymbol() {
        return (char) RANDOM.nextInt(33, 127);
    }

    public TileTest() {
        tile = new Tile(generateSymbol(),
                RANDOM.nextInt(0, 10), RANDOM.nextInt(0, 10));
    }

    @Test
    public void getSymbolTest() {
        Assertions.assertTrue(tile.getSymbol() > 33 && tile.getSymbol() < 127);
    }

    @Test
    public void getStateTest() {
        Assertions.assertEquals(TileState.VISIBLE, tile.getState());
    }

    @Test
    public void setStateTest() {
        tile.setState(TileState.MATCHED);

        Assertions.assertEquals(TileState.MATCHED, tile.getState());
    }

    @Test
    public void getRowTest() {
        Assertions.assertTrue(tile.getRow() > 0);
    }

    @Test
    public void getColTest() {
        Assertions.assertTrue(tile.getCol() > 0);
    }
}
