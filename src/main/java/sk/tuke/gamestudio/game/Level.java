package sk.tuke.gamestudio.game;

import lombok.Getter;
import lombok.Setter;
import sk.tuke.gamestudio.game.generation.FieldFabric;
import sk.tuke.gamestudio.game.generation.strategies.Strategy;

@Setter
@Getter
public class Level {
    private final int levelNumber;
    private final String difficulty;
    private final Field field;
    private final FieldFabric fabric = new FieldFabric();

    public Level(int levelNumber, String difficulty, Strategy strategy) {
        this.levelNumber = levelNumber;
        this.difficulty = difficulty;
        this.field = fabric.getField(strategy);
    }

    public boolean isLevelCompleted() {
        for (int row = 0; row < field.getRowCount(); row++) {
            for (int col = 0; col < field.getColumnCount(); col++) {
                Tile tile = field.getTile(row, col);
                if (tile != null && tile.getState() != TileState.MATCHED) {
                    return false;
                }
            }
        }
        return true;
    }
}
