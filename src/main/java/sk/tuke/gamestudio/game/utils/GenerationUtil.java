package sk.tuke.gamestudio.game.utils;

import java.util.Random;

public class GenerationUtil {
    private static final Random random = new Random();
    private static final char[] SYMBOLS = "ABCDEFGHJKLMNPQRSTUVWXYZ".toCharArray();

    public char[][] generateField(int rowCount, int columnCount) {
        char[][] field = new char[rowCount][columnCount];
        int totalTiles = rowCount * columnCount;
        
        // Ensure even number of tiles for pairs
        if (totalTiles % 2 != 0) {
            totalTiles--;
        }
        
        // Create pairs of symbols
        char[] tiles = new char[totalTiles];
        for (int i = 0; i < totalTiles; i += 2) {
            char symbol = SYMBOLS[random.nextInt(SYMBOLS.length)];
            tiles[i] = symbol;
            tiles[i + 1] = symbol;
        }
        
        // Shuffle the tiles
        for (int i = tiles.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            char temp = tiles[i];
            tiles[i] = tiles[j];
            tiles[j] = temp;
        }
        
        // Fill the field
        int index = 0;
        for (int i = 0; i < rowCount; i++) {
            for (int j = 0; j < columnCount; j++) {
                if (index < tiles.length) {
                    field[i][j] = tiles[index++];
                } else {
                    field[i][j] = '.';
                }
            }
        }
        
        return field;
    }
}
