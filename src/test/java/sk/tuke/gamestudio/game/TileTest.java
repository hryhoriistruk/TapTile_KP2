import org.junit.Assert;
import org.junit.Test;
import org.taptile.core.Tile;
import org.taptile.core.TileState;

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
        Assert.assertTrue(tile.getSymbol() > 33 && tile.getSymbol() < 127);
    }

    @Test
    public void getStateTest() {
        Assert.assertEquals(TileState.VISIBLE, tile.getState());
    }

    @Test
    public void setStateTest() {
        tile.setState(TileState.MATCHED);

        Assert.assertEquals(TileState.MATCHED, tile.getState());
    }

    @Test
    public void getRowTest() {
        Assert.assertTrue(tile.getRow() > 0);
    }

    @Test
    public void getColTest() {
        Assert.assertTrue(tile.getCol() > 0);
    }
}
